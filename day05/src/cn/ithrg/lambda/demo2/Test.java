package cn.ithrg1.lambda.demo2;

/*
    目标: 学会lambda的语法
    作用: 简化函数式接口的匿名内部类的书写, 匿名内部类的作用是快速创建子类
    完整格式:
        (唯一抽象方法的参数) -> {
            重写的方法体
        }
    简化格式：
        1、参数的数据类型可以省略
        2、参数只有一个的时候()可以省略
        3、当方法体只有一行语句的时候{}可以省略，但是{}一旦省略 return 和 ; 需要省略
 */
public class Test {
    public static void main(String[] args) {
        //lambda的完整格式
/*        B b = (int num) -> {
            return num * 2;
        };*/
        //lambda的简化格式
//        B b = num -> num * 2;
        // 大招：快捷键alt+enter，可以实现 匿名内部类 与 lambda 互转！！！
        B b = num -> num * 2;

        int method = b.method(10);
        System.out.println(method);

/*        B b = new B() {
            @Override
            public int method(int num) {
                return num * 2;
            }
        };
        int method = b.method(10);
        System.out.println(method);*/
    }

    private static void demo1() {
    /*        //1. 匿名内部类
            A a = new A() {
                @Override
                public void method() {
                    System.out.println("匿名内部类");
                }
            };*/
        // 可推导的就可省略
        //2. lambda
        A a2 = () -> System.out.println("lambda");
        A a = () -> {
            System.out.println("匿名内部类");
        };
        a.method();
    }
}
