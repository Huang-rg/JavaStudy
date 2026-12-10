package set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/*
    目标：掌握Set集合的基本使用
    特点：大部分无序，不重复，无索引
    学会创建set集合
        构造
            HashSet()
        方法：
            boolean add(E e); 添加元素，返回是否添加成功
            boolean remove(Object o); 根据元素删除，删除条件的第一个
            int size(); 获取集合的长度
            boolean contains(Object o); 判断集合中是否包含某一个元素
    set集合的遍历：
        迭代器：
        增强for：
        forEach：
    HashSet是如何去重的？
        Hash值：
            默认在我们的Object类中提供了一个hashcode()方法默认被native关键字修饰，
            称被native关键字修饰的方法叫做本地方法，这些方法呢和C以及C++语言交互的桥梁底层是C或者C++写的。
            底层是根据真实的内存地址算出来的一个伪地址，我们称为hash值。
        查看代码的快捷键：
            1、双击shift，可以弹出搜索类的框
            2、点击alt+7：展示类中所有的功能和属性到侧边栏
        原则：底层是根据元素的hash值以及equals两个方法决定去重，只有这两个方法都相同才算重复，开始帮我们去重。
        小结：
            包装类，String这些都是重写过equals以及hashcode方法的。

 */
public class Test {
    public static void main(String[] args) {
        HashSet<Student> set = new HashSet<>();

        set.add(new Student("黄瑞刚", 22));
        set.add(new Student("黄瑞刚", 22));
        set.add(new Student("黄瑞刚", 22));
        set.add(new Student("黄瑞刚", 22));

        System.out.println(set.size());


    }
    private static void demo2() {
        HashSet<String> set = new HashSet<>();
        set.add("小张");
        set.add("小王");
        set.add("小李");
        //第一种遍历方式： ---> 仅限有索引的集合使用
        for (int i = 0; i < set.size(); i++) {
            String s = (String) set.toArray()[i];
            System.out.println(s);
        }
        System.out.println("------------------------");
        //第二种遍历方式：通用的遍历方式
        Iterator<String> iterator = set.iterator();
        // boolean hasNext()：判断是否有元素未取出
        // E next()：取出元素，游标往下移动
        while (iterator.hasNext()) {
            String s = iterator.next();
            System.out.println(s);
        }
        System.out.println("------------------------");
        //第三种：增强for
        for (String s : set) {
            System.out.println(s);
        }
        System.out.println("------------------------第四种如下");
        //第四种：forEach
        set.forEach(s -> System.out.println(s));
    }

    private static void demo1() {
        //1、创建HashSet集合对象
        HashSet<String> set = new HashSet<>();
        //2、使用功能
        //add
        set.add("黄瑞刚");
        set.add("张三");
        set.add("李四");
        set.add("王五");
        //remove
        System.out.println(set.remove("张三"));
        //判断contains
        System.out.println(set.contains("李四"));
        //集合的长度
        System.out.println(set.size());
        System.out.println(set);
    }
}
