package cn.ithrg1.AnonymousInnerClass.demo3;

public class Test {
    public static void main(String[] args) {
//        A a = new AImpl();
        B b = new B(){
            @Override
            public void method() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("我爱黄瑞刚");
                }
            }
        };
        b.method();

    }
}
