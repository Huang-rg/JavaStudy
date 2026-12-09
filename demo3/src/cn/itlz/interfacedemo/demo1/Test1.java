package cn.itlz.interfacedemo.demo1;
/*
    目标：掌握接口的定义
        格式：
        1、jdk1.7之前 和 jdk1.8之后
            public interface 接口名{
                // 属性
                // 方法
            }
            public class 类名{
                // 属性
                // 行为
                // 构造
            }
        特点：
            1、接口也不能实例化，不能直接创建对象
            2、接口的属性默认被public static 修饰，支持接口名访问，定义的时候必须给值。
            3、接口的方法被public abstract 修饰，是一个抽象方法。没有方法体
            4、接口没有构造函数的概念，因为接口的成员变量都被static修饰了，不需要通过new 构造函数对属性初始化了，接口出厂设置的时候压根就没有构造的概念。

    作用：定义规则和规范
 */
public class Test1 {
    public static void main(String[] args) {
        System.out.println(A.age);
    }
}
