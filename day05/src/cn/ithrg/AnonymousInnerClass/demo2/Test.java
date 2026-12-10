package cn.ithrg1.AnonymousInnerClass.demo2;

public class Test {
    public static void main(String[] args) {
/*        class XXX extends A {
            @Override
            public void method1() {
                System.out.println("我是重写了抽象类A的方法1");
            }

            @Override
            public void method2() {
                System.out.println("我是重写了抽象类A的方法2");
            }
        }
        new XXX();*/


        A a = new A() {
            @Override
            public void method1() {
                System.out.println("我是重写抽象类A的方法1");

            }

            @Override
            public void method2() {
                System.out.println("我是重写抽象类A的方法2");

            }
        };
    }
}
