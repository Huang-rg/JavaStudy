package cn.itlz.whiledemo;

//！！！不确定循环建议使用while！！！！
/*
    经典案例:
        折纸超过珠峰高度8848m，问要多少次可以？
        已知纸张厚度是0.1mm。
    分析思路：
        （1）将变化的数据记录下来，采用变量记录数据
            int count = 0;
            double paper = 0.1;
        （2）分析循环的动作
            不断的折纸
        （3）分析结束条件
            当paper <= zhufeng
 */
public class WhileDemo2 {
    public static void main(String[] args) {
/*        double zhufeng = 8848;//8848米
        int count = 0;
        double paper = 0.0001;
        while (paper <= zhufeng) {
            paper *= 2;
            count += 1;
            System.out.println("第" + count + "次折纸，纸张厚度是" + paper + "");
        }
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.printf("需要%d次折纸，%n此时的纸张厚度是%s", count, paper);*/
/*        int count = 0;
        for (double i = 0.0001; i <= 8848; i*=2) {
            count += 1;
        }
        System.out.println("需要" + count + "次折纸，纸张厚度是"  + "");*/
//        ======================================
        int count = 0;
        double paper = 0.0001;
        while (true) {
            paper *= 2;
            count += 1;
            if (paper > 8848)break;
        }
        System.out.println("需要" + count + "次折纸，纸张厚度是"  + "");

    }
}
