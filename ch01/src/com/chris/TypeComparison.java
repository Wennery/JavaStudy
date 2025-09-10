package com.chris;

/**
 * @author     Chris
 * @version    1.0
 * @className  TypeComparison
 * @since      2025/9/11 02:08
 */

public class TypeComparison {
    public static void main(String[] args) {
        // 1. 基本数据类型（int）：值独立，赋值时拷贝值
        System.out.println("=== 基本数据类型（int）示例 ===");
        int num1 = 100;
        int num2 = num1; // 赋值：拷贝num1的值（100）给num2

        System.out.println("修改前：num1 = " + num1 + ", num2 = " + num2);
        num2 = 200; // 只修改num2的副本
        System.out.println("修改num2后：num1 = " + num1 + ", num2 = " + num2);
        System.out.println("结论：基本数据类型修改一个变量，不影响另一个\n");


        // 2. 引用数据类型（数组）：共享对象，赋值时拷贝地址
        System.out.println("=== 引用数据类型（数组）示例 ===");
        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1; // 赋值：拷贝arr1的地址（指向同一个数组对象）

        System.out.println("修改前：arr1[0] = " + arr1[0] + ", arr2[0] = " + arr2[0]);
        arr2[0] = 99; // 通过arr2修改数组元素（修改的是共享对象）
        System.out.println("修改arr2后：arr1[0] = " + arr1[0] + ", arr2[0] = " + arr2[0]);
        System.out.println("结论：引用类型（数组）修改对象内容，所有引用都受影响\n");


        // 3. 特殊引用类型（String）：不可变对象，重新赋值会指向新对象
        System.out.println("=== 特殊引用类型（String）示例 ===");
        String str1 = "湖南工学院";
        String str2 = str1; // 赋值：拷贝str1的地址（指向同一个字符串对象）

        System.out.println("修改前：str1 = " + str1 + ", str2 = " + str2);
        str2 = "Hunan Institute of Technology"; // String不可变，此处是创建新对象并让str2指向它
        System.out.println("修改str2后：str1 = " + str1 + ", str2 = " + str2);
        System.out.println("结论：String是不可变引用类型，重新赋值会指向新对象，原引用不受影响");
    }
}

