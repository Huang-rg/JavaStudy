package cn.itlz.operater;
/*
    目标:掌握Java的三元运算符
    格式:
        数据类型 变量名 = 条件表达式 ? 值1 : 值2;
    执行流程:
        首先先执行条件表达式, 如果条件表达式的结果为true,则返回值1,否则返回值2
 */
public class OperatorDemo6 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        // 求两个数的较大值
//        int max = a > b ? a : b;
//        System.out.println("max = " + max);
        // 求两个数的较小值
        int min = a < b ? a : b;
        System.out.println("min = " + min);
    }
}
