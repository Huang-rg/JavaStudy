package cn.itlz.oop.demo13;

/*
    静态成员方法的使用场景：
        在做工具类的时候使用
    什么是工具类？
        类中没有普通的成员变量，因为没有普通的成员变量，所以不需要创建对象
        如果遇到这种情况，请你将所有的方法都定义成静态，方便调用
    常见的工具类：
        Math：
            static int abs(数字)；求一个数的绝对值。
            static double ceil(数字)；求一个数的上界 。
            static double floor(数字)；求一个数的下界 。
            static double pow(a,b)；求a的b次幂 。
            static double sqrt(数字)；求一个数的平方根 。
            static long round(数字)；求一个数的四舍五入 。
*/
public class Test {
    public static void main(String[] args) {
        double abs = Math.abs(-666.666);
        System.out.println(abs);

        double ceil = Math.ceil(10.000000000000000000000000001);
        System.out.println(ceil);
        double floor = Math.floor(10.9999);
        System.out.println(floor);
        System.out.println(Math.pow(2, 3));
        System.out.println(Math.sqrt(16));
        System.out.println(Math.round(99.4));
        demo1();
        demo2();
    }

    private static void demo2() {
        System.out.println(MathUtils.add(1, 9));
//        System.out.println(MathUtils.max(1, 9));
//        System.out.println(MathUtils.min(1, 9));
        /*        MathUtils mathUtils = new MathUtils();
         *//*快捷键介绍
    1：mathUtils.add(1, 9).var ===> int add = mathUtils.add(1, 9);
    2：alt + enter
*//*
        int add = mathUtils.add(1, 9);
        System.out.println(add);
        System.out.println(mathUtils.add(1, 2));
        System.out.println(mathUtils.max(1, 2));
        System.out.println(mathUtils.min(1, 2));*/
    }

    private static void demo1() {
/*        MathUtils mathUtils = new MathUtils();
快捷键介绍
    1：mathUtils.add(1, 9).var ===> int add = mathUtils.add(1, 9);
    2：alt + enter

        int add = mathUtils.add(1, 9);
        System.out.println(add);
        System.out.println(mathUtils.add(1, 2));
        System.out.println(mathUtils.max(1, 2));
        System.out.println(mathUtils.min(1, 2));*/

        System.out.println(MathUtils.min(1, 9));
    }
}
