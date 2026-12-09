package cn.itlz.oop.demo4;
/*
    目标：掌握Java的继承的语法格式

    格式：
        public class 子类 extends 父类{

        }
    好处：
        土话：子类可以使用父类的非私有内容，也可以间接使用父类的私有内容
        官话：继承提高了代码的复用性和维护性，父类中定义的公共内容子类都可以直接使用，父类增加和修改了内容，子类都会跟着一起修改。
        1.代码复用
        2.形成了良好的面向对象的设计
 */
public class Test {
    public static void main(String[] args) {
        //1.创建子类对象
        Zi zi = new Zi();
        //2.使用对象的内容
        System.out.println(zi.fuNum);
        System.out.println(zi.setFuNum1(666));


        zi.fuMethod();
    }
}
