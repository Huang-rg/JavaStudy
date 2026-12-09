package cn.itlz.polymorphic.demo1;
/*
    目标：
        理解多态的概念
            事物的多种形态，可以通过父类类型接收所有子类对象，达到行为多态的目的
        格式：大类型可以接收小类型对象
            父类类型 对象名 = new 子类类型();
        结论：
            多态有前提，两个类型必须有关系才行，要么继承，要么实现（定义一个接口，然后实现这个接口。接口大，实现小。）
 */
public class Test {
    public static void main(String[] args) {
        Fu a = new Zi();
    }
}
