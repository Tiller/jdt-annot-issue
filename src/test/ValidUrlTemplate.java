package test;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE_USE;

@Documented
@Target({ METHOD, FIELD, TYPE_USE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidUrlTemplate {
    UrlValidationType value();

    String message() default "{com.mirakl.domain.validation.url.message}";

    Class<?>[] groups() default {};

}