package cn.itlz.oop.demo12;

public class A {
    int a = 10;
    static int b;
    public static void staticMethod() {
        System.out.println("This is a static method.");
        System.out.println(b);
//        System.out.println(a);
    }
    public void ordinaryMethod() {
        System.out.println("This is an ordinary method.");
        System.out.println(a);
        System.out.println(b);
    }

}
