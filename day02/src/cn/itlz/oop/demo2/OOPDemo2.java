package cn.itlz.oop.demo2;

/*
    目标：
        jvm的内存划分：
            1.本地方法栈：存储本地方法的调用
                为了本地方法开启独立的空间,存放本地方法
            2.程序计数器：
                寄存器，是程序计数器的一种方式,和CPU交互的桥梁
            3.方法区：存储类的结构信息
                存储.class文件加载到内存中字节码对象
            4.栈内存：存储方法的调用和方法中的局部变量
                为了当前正在调用的方法开辟空间,可以存储方法中的局部变量.
            5.堆内存：存储对象
                为了给new出来的对象开辟空间,储存对象相关的成员变量数据,堆中开辟的空间都有默认值.
                整数(byte\short\int\long) --->默认值0
                浮点数(float\double) --->默认值0.0
                字符串(String) --->默认值"\u0000"
                布尔值(boolean) --->默认值false
                引用类型(String\对象\数组) --->默认值null
                其他类型 --->默认值null

 */
public class OOPDemo2 {
    //启动类和测试类
    public static void main(String[] args) {
        Student1 student1 = new Student1();
        System.out.println(student1.getName());
        System.out.println(student1.getHeight());
        System.out.println(student1.getWeight());


    }
}
