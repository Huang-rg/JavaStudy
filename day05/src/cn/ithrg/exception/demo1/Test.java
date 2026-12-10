package cn.ithrg.exception.demo1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

/*
    目标: 理解异常是啥以及异常分类
    异常: 程序中在编译和运行期间出现不正常的现象叫做异常
    异常分类:
        Throwble
            Error: 大部分描述的是硬件相关的问题, 和我们的关系不大
            Exception:
                运行时异常: 描述常识性问题, 编译期间不会有错误提醒, 只有运行的时候发现有问题才会真的报错
                编译时异常: 描述专业性问题, 在编译期间就会有错误提醒, 我们必须处理这个异常以后才能继续编码, 起到提醒强制的作用
    JVM处理异常的态度:
        （1） 创建异常对象
        （2） 将异常信息展示到控制台中, 而且采用红色字体标注
        （3） 终止程序
    自己处理异常
        抓异常：延迟处理
            可以通过throws关键字将异常说明出去，让调用该方法的人处理
        抛异常：才是真正处理异常的方式
            try{
                可能出现的问题代码
                出现问题后不需要执行的代码
            }catch(异常类型1 异常名){
                处理方式
            }catch(异常类型2 异常名){
                处理方式
            }catch(异常类型3 异常名){
                处理方式
            }
            执行流程：
                首先先执行try中的代码，一旦发现异常对象，try剩余的代码将不再执行。就会找catch进行匹配，
                一旦匹配成功则会执行对象catch中的语句体，然后整个 trycatch 结束，如果try没有异常则catch不会执行。
            注意：
                当catch中异常类型有继承关系的话，大类型（父类）的需要放到下面。
 */
public class Test {
    public static void main(String[] args){
        // 快捷键 alt + enter ===> 抛异常

        // 快捷键 alt + ctrl + t（或者全选后看到 Surround ） ===> 抓异常
        try {
            FileInputStream fis = new FileInputStream("D:\\Pictures\\Screenshots\\屏幕截图 2026-11-05 160924.png");
            System.out.println("后续代码");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        System.out.println("后续代码        FileInputStream fis = new FileInputStream(\"w:/a.txt\");\n");

    }

    private static void demo1() {
        int[] arr = {1, 2, 3, 4};
        System.out.println(arr[4]);// 底层创建一个异常对象, 将异常信息展示到控制台中, 而且采用红色字体标注，终止程序

//        Fu fu = new Zi();
//
////        Zi zi = (Zi) fu;
//        Son zi = (Son) fu;
    }
}
