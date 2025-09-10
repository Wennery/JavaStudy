package com.chris;

/**
 * @author Chris
 * @version 1.0
 * @className StudentReferenceDemo
 * @since 2025/9/11
 */

class People {
    String name;
    public People(String name) {
        this.name = name;
    }
}

public class StudentReferenceDemo {
    public static void main(String[] args) {
        // 1. 创建3个独立的Student对象（堆内存中3个不同地址）
        People people1 = new People("张三"); // people1 指向 张三对象
        People people2 = new People("李四"); // people2 指向 李四对象
        People people3 = new People("王五"); // people3 指向 王五对象

        System.out.println("初始状态：");
        System.out.println("student1指向：" + people1.name); // 张三
        System.out.println("student2指向：" + people2.name); // 李四
        System.out.println("student3指向：" + people3.name); // 王五

        // 2. 第一步赋值：people1 = people2
        // people1 现在指向 people2 原来指向的对象（李四对象）
        people1 = people2;
        System.out.println("\n执行 people1 = people2 后：");
        System.out.println("student1指向：" + people1.name); // 李四（和student2相同）
        System.out.println("student2指向：" + people2.name); // 李四（未变）
        System.out.println("student3指向：" + people3.name); // 王五（未变）

        // 3. 第二步赋值：people2 = people3
        // people2 现在指向 people3 原来指向的对象（王五对象）
        people2 = people3;
        System.out.println("\n执行 people2 = people3 后：");
        System.out.println("student1指向：" + people1.name); // 李四（仍指向原来的对象）
        System.out.println("student2指向：" + people2.name); // 王五（和student3相同）
        System.out.println("student3指向：" + people3.name); // 王五（未变）
    }
}
