package test;

import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.ANNOTATION_TYPE;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE;

/**
 * The annotation may be used to define a Schema for a set of elements of the OpenAPI spec, and/or to define additional
 * properties for the schema. It is applicable e.g. to parameters, schema classes (aka "models"), properties of such
 * models, request and response content, header.
 *
 * <p>
 * swagger-core resolver and swagger-jaxrs2 reader engine consider this annotation along with JAX-RS annotations,
 * element type and context as input to resolve the annotated element into an OpenAPI schema definition for such element.
 * </p>
 * <p>
 * The annotation may be used also to override partly (e.g. the name) or fully (e.g providing a completely different
 * representation) the schema of an element; for example if a specific class is provided as value of {@link Schema#implementation()},
 * it will override the element type
 * </p>
 *
 * <p>
 * The annotation {@link ArraySchema} shall be used for array elements; {@link ArraySchema} and {@link Schema} cannot
 * coexist
 * </p>
 *
 * @see <a target="_new" href="https://github.com/OAI/OpenAPI-Specification/blob/3.0.1/versions/3.0.1.md#schemaObject">Schema (OpenAPI specification)</a>
 * @see <a target="_new" href="https://github.com/OAI/OpenAPI-Specification/blob/3.1.0/versions/3.1.0.md#schemaObject">Schema (OpenAPI specification)</a>
 * @see ArraySchema
 **/
@Target({FIELD, METHOD, PARAMETER, TYPE, ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface Schema {

    /**
     * Allows to specify the required mode (RequiredMode.AUTO, REQUIRED, NOT_REQUIRED)
     *
     * RequiredMode.AUTO: will let the library decide based on its heuristics.
     * RequiredMode.REQUIRED: will force the item to be considered as required regardless of heuristics.
     * RequiredMode.NOT_REQUIRED: will force the item to be considered as not required regardless of heuristics.
     *
     * @since 2.2.5
     * @return the requiredMode for this schema (property)
     *
     */
    RequiredMode requiredMode() default RequiredMode.AUTO;

    /**
     * A description of the schema.
     *
     * @return the schema's description
     **/
    String description() default "";

    enum RequiredMode {
        AUTO,
        REQUIRED,
        NOT_REQUIRED;
    }
}
