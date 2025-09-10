package com.chris;

/**
 * @author Chris
 * @version 1.0
 * @className HelloWorld
 * @since 2025/9/10 22:56
 */
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        showDataTypes();
    }

    // 定义一个方法，展示Java 基础数据类型的声明和使用
    public static void showDataTypes() {
        byte b = 127; //解释 byte 数据类型？
        short s = 32767;
        int i = 2147483647;
        long l = 9223372036854775807L;
        float f = 3.4028235E38f;
        double d = 1.7976931348623157E308d;
        boolean bool = true;
        char c = 'a';
        String str = "Hello World!";
        System.out.println("byte: " + b);
        System.out.println("short: " + s);

        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("boolean: " + bool);
        System.out.println("char: " + c);
        System.out.println("String: " + str);
        System.out.println("------------------------------------------------");

    }

    // 定义一个方法，展示Java 运算符的使用
    public static void showOperators() {
        int a = 10;
        int b = 5;
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));

    }

}
