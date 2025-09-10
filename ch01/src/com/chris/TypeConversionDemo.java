package com.chris;

/**
 * @author Chris
 * @version 1.0
 * @className TypeConversionDemo
 * @since 2025/9/11
 */

public class TypeConversionDemo {
    public static void main(String[] args) {
        // 一、自动类型转换（隐式转换）示例
        System.out.println("=== 自动类型转换示例 ===");

        // 1. 基本转换链
        byte b = 100;
        short s = b;  // byte->short
        int i = s;    // short->int
        long l = i;   // int->long
        float f = l;  // long->float（float范围更大）
        double d = f; // float->double

        System.out.println("byte值: " + b);
        System.out.println("byte->short: " + s);
        System.out.println("short->int: " + i);
        System.out.println("int->long: " + l);
        System.out.println("long->float: " + f);
        System.out.println("float->double: " + d);

        // 2. char -> int 转换
        char c = 'A'; // 'A'的ASCII值是65
        int charToInt = c;
        System.out.println("\nchar值: " + c);
        System.out.println("char->int（ASCII值）: " + charToInt);


        // 新增：运算时的隐式转换（自动类型提升）
        System.out.println("\n=== 运算时的隐式转换示例 ===");

        // 示例1：int与double运算，int自动转为double
        int a = 10;
        double bDouble = 3.5;
        double result1 = a + bDouble; // a自动转为double（10.0）后相加
        System.out.println("int(10) + double(3.5) = " + result1 + "（结果为double）");

        // 示例2：byte与int运算，byte自动转为int
        byte byteNum = 20;
        int intNum = 30;
        int result2 = byteNum + intNum; // byteNum自动转为int（20）后相加
        System.out.println("byte(20) + int(30) = " + result2 + "（结果为int）");

        // 示例3：char与int运算（char先转为int再运算）
        char charCode = 'B'; // 'B'的ASCII值是66
        int sum = charCode + 10; // charCode自动转为int（66）后相加
        System.out.println("char('B') + int(10) = " + sum + "（'B'转int后运算）");

        // 示例4：多种类型混合运算，结果自动提升为最大范围类型（double）
        short sNum = 5;
        long lNum = 100L;
        float fNum = 2.5f;
        double mixResult = sNum + lNum + fNum;
        // 转换过程：short->int->long->float->double（最终结果为double）
        System.out.println("short(5) + long(100) + float(2.5) = " + mixResult + "（结果为double）");


        // 二、强制类型转换（显式转换）示例
        System.out.println("\n=== 强制类型转换示例 ===");

        // 1. 大范围转小范围
        double bigNum = 3.14159;
        int smallNum = (int) bigNum; // 小数部分被截断
        System.out.println("double值: " + bigNum);
        System.out.println("double->int（强制转换）: " + smallNum);

        // 2. long转int（数据溢出）
        long largeLong = 2147483648L; // 超过int最大值（2147483647）
        int intFromLong = (int) largeLong;
        System.out.println("long值: " + largeLong);
        System.out.println("long->int（数据溢出）: " + intFromLong);

        // 3. 不兼容类型转换（编译错误）
        // String str = "123";
        // int num = (int) str; // 错误：String与int不兼容
    }
}

