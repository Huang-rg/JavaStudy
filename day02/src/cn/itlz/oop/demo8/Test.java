package cn.itlz.oop.demo8;
/*
    再次审视子类中的属性和行为如何写得更好：
        属性：私有化属性，提供setter和getter方法提高属性的安全
        行为：装代码的容器，代码为了处理数据而活的，我们需要分清楚我们能访问到的数据有哪些。
            （1）局部数据（方法内部的数据）===> 啥都不加
            （2）本类成员数据（对象数据）===> this
            （3）父类相关的数据===> super
        总结：
            this：访问本类相关的数据和行为
            super：访问父类相关的数据和行为
 */
public class Test {
    public static void main(String[] args) {
        Zi zi = new Zi();
        zi.ziMethod();
    }
}
