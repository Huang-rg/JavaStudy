package cn.ithrg1.AnonymousInnerClass.demo1;

/*
    目标：如何快速创建子类对象（子类以后包含实现类！！！）
    1、匿名内部类：
        格式：
            new 已知类型 | 已知接口类型 (对参数赋值){
                对方法进行重写
            }
 */
public class Test {
    public static void main(String[] args) {
        // 传统方式创建子类的对象
//        A a = new AImpl();

/*        class XXX implements A{
            @Override
            public void method() {
                System.out.println("我是重写接口的抽象方法");
            }
        }
        A a = new XXX();*/

        //匿名内部类
        A a = new A() {
            @Override
            public void method() {
                System.out.println("我是重写接口的抽象方法");
            }
        };

        a.method();
    }
}
