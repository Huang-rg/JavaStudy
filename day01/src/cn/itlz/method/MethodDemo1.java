package cn.itlz.method;

import java.util.Scanner;

/*
    格式:
        修饰符 返回值类型 方法名(参数列表){
            方法体
            return 返回值;
        }
        修饰符:public static
            返回值类型:代表方法的运算结果的数据类型,告知调用者采用该类型的变量储存方法的最终运算结果
            如果方法没有返回值结果,使用void代表
        方法名:给方法起的名字,使用小驼峰
        参数列表:本质上就是声明的变量等待接收调用者给的数据,让我们的方法体可以根据调用者的数据去工作,满足每一个调用者的需求,提高方法的通用性
        方法体:方法的主体代码,方法其实可以当成装方法的容器.
        return:1.结束方法 2.将运算结果其实就是返回值带给调用者
        返回值:方法最终运算结果
    目标:
        掌握并深刻理解参数列表和返回值类型的作用.
        1参数列表:
            我们的需要数据是动态变化时,就需要我们将变量声明到参数列表的位置,多个变量使用逗号隔开
            参数列表可以动态接收调用者给的数据,根据调用者的数据动态执行,满足了每一个调用者的需求,提高了方法的通用性
        2返回值类型:
            规定方法的运算结果的类型.

 */
public class MethodDemo1 {
    public static void main(String[] args) {
/*        print(100, 20);
        print(10, 20);
        int result = print(10, 20);
//        System.out.println(result);

        double result2 = compare(10.5, 20.5);
        System.out.println(result2);*/
        boolean result3 = isEven(10);
        System.out.println(result3);
    }

    /*    public static void print(int a, int b) {
            System.out.println(a + b);
        }*/
    public static int print(int a, int b) {
        int c = a + b;
        return c;
    }
/*    public static void print() {
        int a = 10;
        int b = 20;
        System.out.println(a + b);
    }
    public static void method() {
        System.out.println("我是一个新定义的方法");
    }*/

    //
    public static double compare(double num1,double num2) {
/*        来自键盘输入的就不要再参数列表声明了：double num1,double num2
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入两个数字：");
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();*/
        double result = num1 > num2 ? num1 : num2;
//        System.out.println("较大的数字是：" + result);
        return result;
    }

    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

}