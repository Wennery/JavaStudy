package com.chris;

/**
 * @author Chris
 * @version 1.0
 * @className StudentModifyDemo
 * @since 2025/9/11
 */
class Student {

    String name; // 对象内部属性
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class StudentModifyDemo {
    public static void main(String[] args) {
        // 1. 创建3个独立的Student对象
        Student student1 = new Student("张三", 20);
        Student student2 = new Student("李四", 21);
        Student student3 = new Student("王五", 22);

        System.out.println("=== 初始状态 ===");
        System.out.println("student1: " + student1.name + ", " + student1.age); // 张三, 20
        System.out.println("student2: " + student2.name + ", " + student2.age); // 李四, 21
        System.out.println("student3: " + student3.name + ", " + student3.age); // 王五, 22

        // 2. 第一步赋值：student1 = student2（两者指向同一对象）
        student1 = student2;
        System.out.println("\n=== 执行 student1 = student2 后 ===");
        System.out.println("student1: " + student1.name + ", " + student1.age); // 李四, 21（与student2相同）
        System.out.println("student2: " + student2.name + ", " + student2.age); // 李四, 21

        // 3. 修改student2指向的对象的内部属性（影响所有指向该对象的引用）
        student2.name = "李四（修改后）";
        student2.age = 210; // 故意改一个夸张的值便于观察
        System.out.println("\n=== 通过student2修改对象属性后 ===");
        System.out.println("student1: " + student1.name + ", " + student1.age); // 李四（修改后）, 210（受影响）
        System.out.println("student2: " + student2.name + ", " + student2.age); // 李四（修改后）, 210
        System.out.println("student3: " + student3.name + ", " + student3.age); // 王五, 22（不受影响，指向不同对象）

        // 4. 第二步赋值：student2 = student3（student2改指向student3的对象）
        student2 = student3;
        System.out.println("\n=== 执行 student2 = student3 后 ===");
        System.out.println("student1: " + student1.name + ", " + student1.age); // 李四（修改后）, 210（仍指向原对象）
        System.out.println("student2: " + student2.name + ", " + student2.age); // 王五, 22（与student3相同）

        // 5. 再次修改student2指向的对象的属性（此时student2指向student3的对象）
        student2.age = 220;
        System.out.println("\n=== 再次通过student2修改对象属性后 ===");
        System.out.println("student1: " + student1.name + ", " + student1.age); // 李四（修改后）, 210（不受影响，指向不同对象）
        System.out.println("student2: " + student2.name + ", " + student2.age); // 王五, 220（修改后）
        System.out.println("student3: " + student3.name + ", " + student3.age); // 王五, 220（受影响，与student2指向同一对象）
    }
}

