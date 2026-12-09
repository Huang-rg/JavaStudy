package cn.itlz.finaldemo.demo1;

public class Test1 {
    final static int MONDAY = 1;
    final static int TUESDAY = 2;
    final static int WEDNESDAY = 3;
    final static int THURSDAY = 4;
    final static int FRIDAY = 5;
    final static int SATURDAY = 6;
    final static int SUNDAY = 7;



    public static void method(int week) {
        switch (week){
            case MONDAY -> System.out.println("星期一");
            case TUESDAY -> System.out.println("星期二");
            case WEDNESDAY -> System.out.println("星期三");
            case THURSDAY -> System.out.println("星期四");
            case FRIDAY -> System.out.println("星期五");
            case SATURDAY -> System.out.println("星期六");
            case SUNDAY -> System.out.println("星期日");
            default -> System.out.println("输入有误");
//            default -> throw new IllegalArgumentException("输入有误");
        }

    }
}
