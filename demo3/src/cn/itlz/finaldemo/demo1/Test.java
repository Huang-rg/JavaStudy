package cn.itlz.finaldemo.demo1;

import java.util.Scanner;

/*
    final：
        修饰类：该类不能再被继承
            使用场景：当这个类中所有的功能都不让别人重写，足够完美，我们可以采用final修饰我们的类
        修饰方法：该方法不能再被重写
            使用场景：除非我们的方法的代码都不需要别人修改了，我们可以采用final修饰我们的方法否则开发中最好不要使用
        修饰变量：最终变量，该变量只能被赋值一次，我们称为自定义常量。
            局部变量：和普通变量的命名规范是一致小驼峰
            成员变量：自定义常量，每个单词的每个字母都要大写，多个单词之间用下划线连接，例如：MAX_VALUE
            使用场景：
                可以让普通的常量更加见名知意，经常用于作为选项使用。
 */
public class Test {
    // 成员变量：自定义常量，全大写 + 下划线
    static final int MAX_COUNT = 10;
   static final int HUA_FEI_CHONG_ZHI = 1; // 1: 话费充值
   static final int LIU_LIANG_CHA_XUN = 2; // 2: 流量充值
   static final int KUAN_DAI_YE_WU = 3;
   static final int REN_GONG_FU_WU = 0;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入您的选择");
        int choice = scanner.nextInt();
        switch(choice){
            case HUA_FEI_CHONG_ZHI -> System.out.println("话费充值");
            case LIU_LIANG_CHA_XUN -> System.out.println("流量查询");
            case KUAN_DAI_YE_WU -> System.out.println("宽带业务");
            case REN_GONG_FU_WU -> System.out.println("人工服务");
            default -> System.out.println("输入有误");
        }
    }

    private static void demo1() {
        // 局部变量：小驼峰
        final int maxAge = 18;
        // maxAge = 20;   // 编译报错：不能再次赋值

        System.out.println(maxAge);
        System.out.println(MAX_COUNT);
    }
}
