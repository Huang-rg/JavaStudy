package cn.itlz.oop.demo2;
/*
    如何写好类之属性：如何写好属性呢？？？
        属性：
            私有化成员变量，提供setter和getter方法来去访问，提高了数据的安全性。

    封装的概念：
        为了提高代码复用性以及安全性的机制都叫做封装，隐藏实现细节，对外提供公共的访问方式
        例如：
            1.将代码抽取到方法中，该方法可以重复调用，提高代码的复用性
            2.将多个变量封装到类中的成员变量区域，可以根据类重复创建n个对象，类只需要定义一次，提高代码的复用性
            3.java为了提高数据和行为的安全性，提供了private关键字，这个关键字的作用是：
            被private修饰的内容只能在本类中使用，其他类不能直接访问！！！
            为私有化的成员变量提供了setter和getter方法来访问。


 */
public class OOPDemo1 {
    //启动类和测试类
    public static void main(String[] args) {
        // 创建对象
        Student1 student1 = new Student1();

        student1.setName("");
        student1.setAge(666);
        System.out.println(student1.getName());
        System.out.println(student1.getAge());
        student1.study();

    }

}
