package cn.itlz.string;

import java.util.Scanner;

/*
模拟用户登录
系统正确的登录名和密码是：itheima/123456
请在控制台开发一个登录界面，接收用户输入的登录名和密码
判断用户是否登录成功，登录成功后展示：“欢迎进入系统!”，即可停止程序（注意：要求最多给用户三次登录机会）
 */
public class Test1 {
    public static void main(String[] args) {
        //创建键盘录入对象，访问里面的功能，接收键盘输入的数据
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            System.out.println("请输入用户名：");
            String username = scanner.next();
            System.out.println("请输入密码：");
            String password = scanner.next();
            //对比用户输入的用户名和密码是否为：itheima/123456 ，我们一定要使用equals方法来进行对比而不能使用==比较
            if (username.equals("itheima") && password.equals("123456")) {
                System.out.println("欢迎进入系统!");
                break;// 结束循环
            } else {
                if ((2 - i) == 0) {
                    System.out.println("第三次输入机会用光，用户名或密码依旧错误，请联系管理员解锁");
                } else {
                    System.out.println("用户名或密码错误!请重新输入，您还有" + (2 - i) + "次机会");
                }
            }
            //使用循环解决重复录入的问题。
        }


    }
}
