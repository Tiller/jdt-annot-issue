package test;

import java.lang.reflect.Method;

public class EnumExpression {

    public <T extends Enum<T>> T valueOf(String fqdn, String value) {
        try {
            return (T) getEnumMethod(fqdn, "valueOf", String.class).invoke(null, value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Method getEnumMethod(String fqdn, String methodName, Class<?>... parameterTypes) throws ClassNotFoundException, NoSuchMethodException {
        Class<?> _class = Class.forName(fqdn);

        if (!_class.isEnum()) {
            throw new RuntimeException("err");
        }

        return _class.getDeclaredMethod(methodName, parameterTypes);
    }
}
