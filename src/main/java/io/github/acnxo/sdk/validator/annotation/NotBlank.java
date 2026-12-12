package io.github.acnxo.sdk.validator.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * NotBlank
 *
 * <p>标记字段不得为空白：作用于 {@code CharSequence} 时按 trim 后是否为空判定。</p>
 *
 * @author CNXNC
 * @since 20261213
 */
@Target({ElementType.FIELD, ElementType.RECORD_COMPONENT})
@Retention(RetentionPolicy.RUNTIME)
public @interface NotBlank {
    String message() default "不能为空白";
}
