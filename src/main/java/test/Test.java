package test;


import java.util.Objects;
import java.util.function.Predicate;


public class Test {
    enum MyEnum {
        A, B
    }

    EnumExpression enumExpression = new EnumExpression();

    public void test() {
        assertThatEquals((MyEnum) enumExpression.valueOf("test.Test.MyEnum", "A")).test(MyEnum.A);
    }

    public static <T> Predicate<T> assertThatEquals(T elm) {
        return elm2 -> Objects.equals(elm, elm2);
    }
}
