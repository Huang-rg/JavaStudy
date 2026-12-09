package cn.itlz.polymorphic.demo4;

import cn.itlz.interfacedemo.demo3.Animal;
import cn.itlz.interfacedemo.demo3.Cat;
import cn.itlz.interfacedemo.demo3.Dog;

/*
    目标：理解多态的的弊端：在多态格式下不能使用子类特有内容
    原因：为啥不能使用子类特有内容？？？
        我们方法定义者在定义方法时，可以接收所有的子类，而不是某一个子类，所以只能访问这些子类都有的内容，不能访问某个子类特有内容！！！
    如何解决多态的弊端：
        多态转型：
            向上转型：多态本质就是一种向上转型，把子类看成父类，只能访问父类内容
            向下转型：把父类“还原”成子类，一定是还原！！！否则会出现类型转换异常（ClassCastException）
                语法格式：子类类型 对象名 = (子类类型)父类引用;
                如何避免类型转换异常（ClassCastException）？
                    1. instanceof关键字
                        语法格式：对象 instanceof 类型 得到一个boolean判断该对象是否属于该类型
 */
public class Test {
    public static void main(String[] args) {
/*        // 多态格式创建对象
        Animal animal = new Dog("哈士奇", "白色");
        // 使用对象功能
        animal.eat();
//        animal.swim();*/
        method(new Dog("哈士奇", "白色"));
        method(new Cat("布偶", "白色"));
    }

    public static void method(Animal animal) {
        animal.eat();
        // 将其还原成子类类型 ===> 向下转型
        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;
            dog.swim();
        }
    }
}

