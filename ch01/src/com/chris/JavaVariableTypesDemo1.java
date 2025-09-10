package com.chris;

/**
 * @author Chris
 * @version 1.0
 * @className JavaVariableTypesDemo11
 * @since 2025/9/11 01:18
 */

public class JavaVariableTypesDemo1 {

    // -----------------------------
    // 类（静态）变量：被类的所有实例共享（只有一份副本）
    // 当类被加载时，这些变量属于类本身而非某个实例
    // -----------------------------
    static int staticCounter;            // 默认为 0
    static String staticMessage = "这是静态（类）变量";

    // -----------------------------
    // 实例变量（非 static）：每个对象都有自己的一份
    // -----------------------------
    int instanceId;                      // 每个实例各自维护
    String instanceName;

    // 构造器：创建实例并初始化实例变量
    public JavaVariableTypesDemo1(int id, String name) {
        this.instanceId = id;
        this.instanceName = name;
    }

    public static void main(String[] args) {
        System.out.println("=== 静态变量与实例变量 演示 ===");

        // 访问静态变量（推荐通过类名访问以示清晰）
        System.out.println("初始 staticCounter = " + JavaVariableTypesDemo1.staticCounter);
        System.out.println("staticMessage = " + JavaVariableTypesDemo1.staticMessage);

        // 调用静态方法（无需实例）
        showDataTypes();

        // 在静态方法（main）中创建实例并演示实例变量
        JavaVariableTypesDemo1 obj1 = new JavaVariableTypesDemo1(1, "对象一");
        JavaVariableTypesDemo1 obj2 = new JavaVariableTypesDemo1(2, "对象二");

        // 修改静态变量（对所有实例可见）
        staticCounter = 10;
        System.out.println("设置 staticCounter = 10 后，obj1 和 obj2 看到的 staticCounter 都是："
                + JavaVariableTypesDemo1.staticCounter);

        // 修改实例变量（每个对象独立）
        obj1.instanceName = "实例一（已改名）";
        System.out.println("obj1.instanceName = " + obj1.instanceName);
        System.out.println("obj2.instanceName = " + obj2.instanceName);

        // 调用实例方法（必须通过实例调用）
        obj1.showInstanceData();
        obj2.showInstanceData();

        // 静态方法不能直接访问非静态成员（下面的示例是错误的，注释以便课堂讲解）
        /*
        // 以下代码若取消注释会编译失败：
        // System.out.println(instanceName); // 编译错误：无法从静态上下文中引用非静态 变量
        // showInstanceData(); // 编译错误：无法从静态方法直接调用非静态方法
        */

        // 如果在静态方法中需要访问实例字段或方法，应先创建或获得实例：
        JavaVariableTypesDemo1 temp = new JavaVariableTypesDemo1(3, "临时对象");
        temp.showInstanceDataFromStaticContext();

        // final 示例（常量）
        final int MAX_USERS = 100;
        System.out.println("MAX_USERS = " + MAX_USERS);

        // 小结输出
        System.out.println("--- 演示结束 ---");
    }

    // -----------------------------
    // 静态方法：可以在没有任何实例的情况下被调用
    // 适合工具方法、工厂方法或与具体实例状态无关的操作
    // -----------------------------
    public static void showDataTypes() {
        // 演示几种基本类型字面量（简洁输出，课堂可逐个解释）
        byte b = 127;
        int i = 1000;
        long L = 1000L;
        float f = 3.14f;
        double d = 3.1415926;
        char ch = '中';
        boolean flag = true;
        String s = "示例字符串";

        System.out.println("byte=" + b + ", int=" + i + ", long=" + L);
        System.out.println("float=" + f + ", double=" + d);
        System.out.println("char=" + ch + ", boolean=" + flag + ", String=" + s);
        System.out.println("说明：整数字面量默认是 int；小数字面量默认是 double；long/f需要后缀 L，float 需要后缀 f。");
    }

    // -----------------------------
    // 实例方法：操作对象的实例数据（可以访问实例变量和静态变量）
    // -----------------------------
    public void showInstanceData() {
        System.out.println("实例方法 showInstanceData(): instanceId=" + this.instanceId
                + ", instanceName=" + this.instanceName
                + ", staticCounter=" + JavaVariableTypesDemo1.staticCounter);
    }

    // 在静态上下文（如 main）中通过实例调用实例方法来访问实例数据
    public void showInstanceDataFromStaticContext() {
        System.out.println("从静态上下文调用的实例方法：instanceId=" + instanceId + ", name=" + instanceName);
    }
}
