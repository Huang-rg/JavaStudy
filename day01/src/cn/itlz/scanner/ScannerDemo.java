package cn.itlz.scanner;
/*
    目标：掌握jdk提供的scanner类成功接收键盘录入的整数、小数、字符串
    步骤：
        1、导入Scanner类
            import java.util.Scanner;
        2、创建Scanner对象
            Scanner sc = new Scanner(System.in);
        3、调用Scanner对象的功能完成接收整数、小数、字符串
 */

//1、导入Scanner类
import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
//2、创建Scanner对象
        Scanner sc = new Scanner(System.in);
//3、调用Scanner对象的功能完成接收整数、小数、字符串
        System.out.print("请输入一个整数：");
        int num = sc.nextInt();
        System.out.println("你输入的整数是：" + num);
        System.out.print("请输入一个小数：");
        double num2 = sc.nextDouble();
        System.out.println("你输入的小数是：" + num2);
        System.out.println("请输入你的建议：");
        String str = sc.next();
        System.out.println("你的输入是：" + str);

    }
}
