package cn.itlz.oop.demo;
//类:手机类，描述手机这个事物 ---> 就那我的手机作为例子吧...
public class Phone {
//    属性---->成员变量
    //容量
    String capacity;
    //屏幕大小
    double screenSize;
    //颜色
    String color;
    //品牌
    String brand;
    //型号
    String model;

//    行为--->和方法比就少了static的就叫成员方法
    //
    public void call(String number) {
        System.out.println("正在打电话");
    }
    public void sendMessage(String message) {
        System.out.println("正在发送短信");
    }
}
