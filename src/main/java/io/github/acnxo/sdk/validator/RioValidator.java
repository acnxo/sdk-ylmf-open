package io.github.acnxo.sdk.validator;

import io.github.acnxo.sdk.validator.annotation.Cascade;
import io.github.acnxo.sdk.validator.annotation.Required;
import io.github.acnxo.sdk.validator.model.ValidationError;

import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;




/**
 * SimpleValidator
 *
 * @author CNXNC
 * @since 20261208
 */
public final class RioValidator {

    /** 反射字段缓存：类 -> 所有实例字段（含父类） */
    private static final Map<Class<?>, List<Field>> FIELD_CACHE = new ConcurrentHashMap<>();

    public static List<ValidationError> validate(Object bean) {
        List<ValidationError> errors = new ArrayList<>();
        validate(bean, "", errors, new IdentityHashMap<>());
        return errors;
    }

    private static void validate(Object bean, String path,
                                 List<ValidationError> errors,
                                 IdentityHashMap<Object, Boolean> visiting) {
        if (bean == null) {
            return;
        }
        // 防止循环引用导致无限递归
        if (visiting.put(bean, Boolean.TRUE) != null) {
            return;
        }
        try {
            for (Field field : fieldsOf(bean.getClass())) {
                Required required = field.getAnnotation(Required.class);
                Cascade cascade = field.getAnnotation(Cascade.class);
                Object value = readField(field, bean);
                String fieldPath = path.isEmpty()
                        ? field.getName()
                        : path + "." + field.getName();

                if (required != null && isEmpty(value, required)) {
                    errors.add(new ValidationError(fieldPath, required.message()));
                    continue; // 已判空，不再级联
                }

                if (cascade != null && value != null) {
                    cascadeValidate(value, fieldPath, errors, visiting);
                }
            }
        } finally {
            visiting.remove(bean);
        }
    }

    private static void cascadeValidate(Object value, String path,
                                        List<ValidationError> errors,
                                        IdentityHashMap<Object, Boolean> visiting) {
        if (value instanceof Iterable<?> iterable) {
            int i = 0;
            for (Object item : iterable) {
                validate(item, path + "[" + i++ + "]", errors, visiting);
            }
        } else if (value.getClass().isArray()) {
            int len = Array.getLength(value);
            for (int i = 0; i < len; i++) {
                validate(Array.get(value, i), path + "[" + i + "]", errors, visiting);
            }
        } else {
            validate(value, path, errors, visiting);
        }
    }

    private static boolean isEmpty(Object value, Required required) {
        if (value == null) {
            return true;
        }
        if (value instanceof CharSequence cs) {
            return required.allowBlank()
                    ? cs.length() == 0
                    : cs.toString().trim().isEmpty();
        }
        if (value instanceof Collection<?> c) {
            return !required.allowEmpty() && c.isEmpty();
        }
        if (value instanceof Map<?, ?> m) {
            return !required.allowEmpty() && m.isEmpty();
        }
        if (value.getClass().isArray()) {
            return !required.allowEmpty() && Array.getLength(value) == 0;
        }
        return false;
    }

    private static Object readField(Field field, Object bean) {
        try {
            field.setAccessible(true);
            return field.get(bean);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("无法读取字段: " + field, e);
        }
    }

    private static List<Field> fieldsOf(Class<?> clazz) {
        return FIELD_CACHE.computeIfAbsent(clazz, c -> {
            List<Field> list = new ArrayList<>();
            Class<?> cur = c;
            while (cur != null && cur != Object.class) {
                for (Field f : cur.getDeclaredFields()) {
                    if (f.isSynthetic() || Modifier.isStatic(f.getModifiers())) {
                        continue;
                    }
                    list.add(f);
                }
                cur = cur.getSuperclass();
            }
            return list;
        });
    }
}
