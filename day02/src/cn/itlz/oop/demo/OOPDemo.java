package cn.itlz.oop.demo;

/*
    目标：
        (1)理解类和对象的关系
            类：一组相同属性和行为的集合，泛指一类事物
            对象：该类事物的具体存在的个体，特质具体事物，数据都是具体的。
        (2)描述一类事物的方向
            属性（数据）：采用成员变量来去记录数据。
            行为（功能）：采用成员方法来去实现功能。
//注意：先有类才有对象，不能先有对象不然复用性很差。定义类之后，根据类创建无数个对象。
        (3)定义类
            格式：
                public class 类名{
                //属性 ---> 成员变量

                //行为 ---> 成员方法
                }
        (4)根据类产生对象
            格式:
                类名 对象名 = new 类名();
        (5)使用对象
           使用属性和行为
           格式:
                对象名.属性名 = 数据;
                sout(对象名.属性名)

                返回值类型 变量名 = 对象名.方法名(对参数赋值);

        总结：对象是一种特殊的数据结构，可以认为是复杂的容器，引用数据类型变量，可以记录一个事物相关的数据！！！
            2.所有的类都叫做自定义的引用数据类型...也叫复杂数据类型
 */
public class OOPDemo {
    public static void main(String[] args) {
//        1.创建手机对象
        Phone phone1 = new Phone();
        //我的手机
        phone1.brand = "iphone";
        phone1.model = "16ProMax";
        phone1.color = "黑色钛金属";
        phone1.capacity = "256G";
        phone1.screenSize = 6.9;
        //我想要的尺寸的手机
        Phone phone2 = new Phone();
        phone2.brand = "小米";
        phone2.model = "16Pro";
        phone2.capacity = "256G";
        phone2.color = "白色钛金属";
        phone2.screenSize = 6.3;
        Phone phone3 = new Phone();
        System.out.println(phone1.brand);
    }

}
