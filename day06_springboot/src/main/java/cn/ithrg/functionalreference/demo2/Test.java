package cn.ithrg.functionalreference.demo2;

/*
    概念：方法引用
    简化lambda的书写
    作用：创建函数式接口的子类对象
    理念：当我们对函数式接口的抽象方法重写时，发现其他地方由我们钟意的方法，
        我们可以引入别人的方法体作为自己的方法体
    偷法：
        （1）偷别人的实例方法
            对象::实例方法
        （2）偷别人的静态方法
            类名::静态方法
        （3）偷别人的构造方法
        （4）偷别人的的特殊方法
 */
public class Test {
    public static void main(String[] args) {
        //1、旧方法。匿名内部类格式
/*        A a = new A() {
            @Override
            public void test() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("我爱黄瑞刚");
                }
            }
        };*/

        //2、lambda格式
/*        A a = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("我爱黄瑞刚");
            }
        };*/

        //3、
/*        A a = () -> {
            new B().fun();
        };*/

        //4、方法引用 --->（2）偷别人的静态方法 ---> 有static = 静态方法
        A a = B::fun; // 偷B类的静态方法fun
        a.test();
    }
}
