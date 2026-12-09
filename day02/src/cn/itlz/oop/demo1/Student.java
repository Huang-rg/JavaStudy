package cn.itlz.oop.demo1;
/*
    目标：如何写好一个类？？？
        属性：

        行为：（一般指方法）
            如何写好行为呢？？？
                成员方法装代码的容器，代码处理数据的载体，在成员方法中可以访问。
                在成员方法中能访问到数据：
                1.成员变量数据，对象的数据称为成员数据
                2.访问方法内部以及方法参数的数据，称为局部数据。
                但是如果这两者数据有冲突，咋办？？？
                采用this来解决，this表示当前对象。访问的对象的数据，不是方法内部的数据（即不是局部数据）。
 */

public class Student {
    String name;// 这里的数据很少改了。
    int age;

    //    方法 ===> 成员方法
    public void study(String name) {
//        String name = "张三";
        System.out.println(this.name + "和" + name + "正在好好学习");
    }
}
