package cn.ithrg.functionalreference.demo4;

/*
    概念：方法引用
    简化lambda的书写
    作用：创建函数式接口的子类对象
    理念：当我们对函数式接口的抽象方法重写时，发现其他地方由我们钟意的方法，
        我们可以引入别人的方法体作为自己的方法体
    偷法：
        （1）偷别人的实例方法
            对象::方法名
        （2）偷别人的静态方法
            类名::方法名
        （3）偷别人的构造方法
            类名::new
        （4）偷别人的的特殊方法
            类名::方法名
            当我们对函数式接口的抽象方法进行重写的时候，发现抽象方法第一个参数内部的方法是我们想偷的，
            抽象方法剩余的参数刚好和要偷的方法吻合才符合特殊方法引用

 */
public class Test {
    public static void main(String[] args) {
        //老方法
/*        A a = new A() {
            @Override
            public void test(ErShouCheSeller esc, String brand, String status, int price) {
                System.out.println("brand:" + brand);
                System.out.println("status:" + status);
                System.out.println("price:" + price);
            }
        };*/

        //lambda
/*        A a = (esc, brand, status, price) -> {
            System.out.println("brand:" + brand);
            System.out.println("status:" + status);
            System.out.println("price:" + price);
        };*/

/*        A a = (esc, brand, status, price) -> {
            esc.introduceCar(brand, status, price);
        };*/

        A a = ErShouCheSeller::introduceCar;

        a.test(new ErShouCheSeller(), "xiaomisu7", "全新车", 220000);
    }
}