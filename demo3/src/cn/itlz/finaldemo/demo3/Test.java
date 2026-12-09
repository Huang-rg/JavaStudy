package cn.itlz.finaldemo.demo3;

/*
    目标：掌握枚举的作用
    作用：更加专业的描述选项，屏蔽非法选项，
    本质：其实就是类，将构造函数私有化，维护若干对象而已。
    好处：使用对象表示选项，而对象的数量可以固定的，没有非法选项，非常的专业！！！
    格式：
        public enum 枚举类名 {
            对象1, 对象2, 对象3, ...;
        }
 */
public class Test {
    public static void main(String[] args) {
//        method(Week.FRIDAY);
//        System.out.println(Week.FRIDAY);
//        Week.FRIDAY = null;

        System.out.println(System.getProperty("java.version"));
        System.out.println(System.getProperty("java.home"));

    }

    public static void method(Week week) {
        switch (week) {
            case MONDAY -> System.out.println("星期一");
            case TUESDAY -> System.out.println("星期二");
            case WEDNESDAY -> System.out.println("星期三");
            case THURSDAY -> System.out.println("星期四");
            case FRIDAY -> System.out.println("星期五");
            case SATURDAY -> System.out.println("星期六");
            case SUNDAY -> System.out.println("星期日");
            default -> System.out.println("输入有误");
        }
    }
}
