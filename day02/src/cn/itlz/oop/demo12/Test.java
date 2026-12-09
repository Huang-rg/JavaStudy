package cn.itlz.oop.demo12;
/*
    目标：
        static修饰成员方法的作用
    特点：
        支持类名访问
    注意事项：
        静态的方法只能访问静态的属性以及其他静态的方法。不能访问非静态的东西
        静态支持类名调用，而此时没有创建对象，非静态的东西必须保证先创建对象之后才能在堆中进行值的初始化，否则不能使用！！！

 */
public class Test {
    public static void main(String[] args) {
//        A.ordinaryMethod();
        A.staticMethod();
        //非静态的方法必须的创建对象
        A a = new A();
        a.ordinaryMethod();
//        Test.method();
//        method();
    }


    public static void method() {
        System.out.println("我是无参数无返回值得方法");
    }
}
