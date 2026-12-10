package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
    目标：掌握集合的各种遍历方式
    第一步：普通for，适合有索引的单列集合
    第二种：迭代器，适合有索引和没索引的单列集合
        步骤：
            1、通过Iterator 集合.iterator(); 得到迭代器对象
            2、使用迭代器对象的hasNext()和next()方法遍历集合
                hasNext()：判断是否有元素未取出
                next()：取出元素，游标往下移动
        注意事项：
            在迭代器遍历集合的时候不能使用集合的方法进行增删的操作。
    第三种：增强for，适合所有单列集合
    第四种：jdk8的新特性
        集合.forEach(元素->{
            对元素操作即可
        })

 */
public class Test2 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("小张");
        list.add("小王");
        list.add("小李");
        //第一种遍历方式： ---> 仅限有索引的集合使用
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            System.out.println(s);
        }
        System.out.println("------------------------");
        //第二种遍历方式：通用的遍历方式
        Iterator<String> iterator = list.iterator();
        // boolean hasNext()：判断是否有元素未取出
        // E next()：取出元素，游标往下移动
        while (iterator.hasNext()) {
            String s = iterator.next();
            System.out.println(s);
        }
        System.out.println("------------------------");
        //第三种：增强for
        for (String s : list) {
            System.out.println(s);
        }
        System.out.println("------------------------第四种如下");
        //第四种：forEach
        list.forEach(s -> System.out.println(s));





    }
}