package com.chris;



/**
 * @author Chris
 * @version 1.0
 * @className JavaVariableTypesDemo
 * @since 2025/9/11 01:07
 */
public class JavaVariableTypesDemo {

    // 类/实例变量（Field）的默认值示例（未显式初始化时的默认值）
    static int classInt;           // 默认值 0
    static double classDouble;     // 默认值 0.0
    static boolean classBool;      // 默认值 false
    static String classString;     // 默认值 null

    public static void main(String[] args) {
        System.out.println("=== 基本类型与引用类型 示例 ===");
        showDataTypes();

        showLiteral();
        System.out.println("\n=== 声明与赋值 示例 ===");
        declarationAndAssignmentDemo();

        System.out.println("\n=== 局部变量必须初始化（讲解用示例注释） ===");
        uninitializedLocalVariableDemo();

        System.out.println("\n=== 多变量声明与链式赋值 ===");
        multipleDeclarationAndChainingDemo();

        System.out.println("\n=== 类/实例变量的默认值 ===");
        fieldDefaultValuesDemo();

        System.out.println("\n=== 作用域（scope）示例 ===");
        scopeDemo();

        System.out.println("\n=== final 常量 示例 ===");
        finalDemo();
    }

    // 演示各种基本数据类型与引用类型，以及常用字面量后缀
    public static void showDataTypes() {
        // 整数类型（byte, short, int, long）
        byte b = 127;   // 1 字节，范围 -128 .. 127
        short s = 32767; // 2 字节
        int i = 2147483647; // 4 字节 (常用整型)
        long l = 9223372036854775807L; // 8 字节，整数字面量加 L 表示 long

        // 浮点类型（float, double）
        float f = 3.4028235E38f;   // 32 位，字面量后加 f 或 F
        double d = 1.7976931348623157E308d; // 64 位，d 可省略

        // 布尔与字符
        boolean bool = true;       // 只有 true / false 两个值
        char c = 'a';              // 单个字符，使用单引号（char 是 UTF-16 单元）

        // 引用类型（示例：String）
        String str = "Hello World!"; // 使用双引号，String 是对象引用类型

        // 输出便于课堂演示
        System.out.println("byte: " + b + "  // 1 字节");
        System.out.println("short: " + s + " // 2 字节");
        System.out.println("int: " + i + " // 4 字节");
        System.out.println("long: " + l + " // 8 字节，末尾 L");
        System.out.println("float: " + f + " // 单精度，末尾 f");
        System.out.println("double: " + d + " // 双精度");
        System.out.println("boolean: " + bool);
        System.out.println("char: " + c + " // 单字符，单引号");
        System.out.println("String: " + str + " // 引用类型（可为 null）");
        System.out.println("------------------------------------------------");
    }

    // 声明（declare）与赋值（assign / initialize）
    public static void declarationAndAssignmentDemo() {
        int maxHealth;    // 声明（局部变量还没有默认值）
        maxHealth = 100;  // 赋值 / 初始化
        System.out.println("maxHealth = " + maxHealth);

        int lives = 3;    // 声明并初始化
        System.out.println("lives = " + lives);

        // 局部变量在使用前必须被初始化（这一点与类/实例变量不同）
    }

    // 用注释展示局部变量未初始化会导致的问题（用于课堂讲解）
    public static void uninitializedLocalVariableDemo() {
        /*
        int x;
        System.out.println(x); // 局部变量 x 在使用前尚未初始化，编译器不允许
        */
        System.out.println("局部变量必须显式初始化后才能使用；类/实例变量有默认值。");
    }

    // 同时声明多个变量与链式赋值
    public static void multipleDeclarationAndChainingDemo() {
        int a, b;    // 同时声明多个局部变量
        a = b = 1;   // 链式赋值：先赋给 b，再把 b 的值赋给 a
        System.out.println("a = " + a + ", b = " + b);

        int x = 5, y; // 声明时可以部分初始化
        y = 10;
        System.out.println("x = " + x + ", y = " + y);
    }

    // 类/实例变量的默认值与局部变量的对比
    public static void fieldDefaultValuesDemo() {
        System.out.println("classInt (默认值) = " + classInt);
        System.out.println("classDouble (默认值) = " + classDouble);
        System.out.println("classBool (默认值) = " + classBool);
        System.out.println("classString (默认值) = " + classString + "  // null 表示不引用任何对象");
        System.out.println("说明：类/实例变量 JVM 会提供默认值；局部变量则没有默认值。");
    }

    // 作用域（scope）示例：方法作用域与块作用域
    public static void scopeDemo() {
        int outer = 100; // 方法内的局部变量，在整个方法块中可见
        System.out.println("outer = " + outer);

        {
            int inner = 200; // 块作用域，仅在此花括号内可见
            System.out.println("inner = " + inner);
            System.out.println("outer 在块内仍可见，outer = " + outer);
        }

        System.out.println("离开块后，inner 不可见（作用域结束）。");
    }

    // final 常量示例（约定使用全大写命名）
    public static void finalDemo() {
        final int MAX_USERS = 100; // 一旦初始化不可变
        System.out.println("MAX_USERS = " + MAX_USERS);
        System.out.println("final 用于表示常量或不可变配置。");
    }

    public static void showLiteral() {
        // 输出常见的字面量
        System.out.println("整型字面量：" + 123);
        System.out.println("浮点型字面量：" + 123.456);
        System.out.println("字符字面量：" + 'a');
        System.out.println("布尔型字面量：" + true);
        System.out.println("字符串字面量：" + "Hello World!");
        System.out.println("------------------------------------------------");
        System.out.println("特殊字符：");
        System.out.println("\\n: " + "\n");
        System.out.println("\\t: " + "\t");
    }


}
