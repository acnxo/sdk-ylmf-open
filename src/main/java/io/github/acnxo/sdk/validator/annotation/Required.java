package io.github.acnxo.sdk.validator.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Required
 *
 * <p>标记字段必填，可通过 {@link #allowBlank()} 与 {@link #allowEmpty()}
 * 分别放开空白字符与空集合的判定。</p>
 *
 * @author CNXNC
 * @since 20261213
 */
@Target({ElementType.FIELD, ElementType.RECORD_COMPONENT})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Required {

    String message() default "该字段不能为空";

    /** 仅对 CharSequence 生效：false 时 trim 后为空也算缺失 */
    boolean allowBlank() default false;

    /** 仅对集合、Map、数组生效：false 时 size == 0 也算缺失 */
    boolean allowEmpty() default false;
}
