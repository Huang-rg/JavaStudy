package cn.ithrg1.lambda.demo1;
/*
    目标:
        lambda是jdk8出现的新特性,用于简化函数式接口的匿名内部类的简化写法

    函数式接口:
        有且只有一个抽象方法的接口我们称为函数式接口, 和其他因素无关, 可以通过@FunctionalInterface修饰检验是否正确

 */
public class Test {
    public static void main(String[] args) {
        //使用匿名内部类的方式实现
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("线程启动了");
            }
        };
        new Thread(r).start();

        //使用lambda表达式实现
        Runnable r2 = () -> System.out.println("线程启动了");
        new Thread(r2).start();

        //简化
        new Thread(() -> System.out.println("线程启动了")).start();
    }
}
