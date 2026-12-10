package oop.demo2;
/*
    目标：
        jvm的内存划分：
            1.栈内存：存储方法的调用和方法中的局部变量
            2.堆内存：存储对象
            3.方法区：存储类的结构信息
            4.本地方法栈：存储本地方法的调用
            5.程序计数器：
                寄存器，是程序计数器的一种方式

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
