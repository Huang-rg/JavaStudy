package cn.itlz.scanner;
/*
导包
创建对象
通过对象的方法来接收数据
 */

import java.util.Scanner;

public class ScannerDemo1 {
    public static void main(String[] args) {
//2、创建Scanner对象
        Scanner sc = new Scanner(System.in);
//3、调用Scanner对象的功能完成接收整数、小数、字符串
//      键盘录入两个整数求出两个整数的较大值
        System.out.print("请输入一个整数：");
        int num = sc.nextInt();
        System.out.print("请再输入一个整数：");
        int num2 = sc.nextInt();

        int max = num > num2 ? num : num2; // Fixed: Changed from < to <=
        int min = num < num2 ? num : num2; // Fixed: Changed from < to <=
        System.out.println("你输入的两个整数最大的是：" + max);

/*        if (num > num2) {
            System.out.println("你输入的两个整数最大的是：" + num);
        } else if (num2 > num) {
            System.out.println("你输入的两个整数最大的是：" + num2);
        } else {
            System.out.println("你输入的两个整数是：" + num + "和" + num2 + "，它们是相等的！");
        }*/

    }
}