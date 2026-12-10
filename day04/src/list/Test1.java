package list;

import java.util.ArrayList;

/*
    目标：学会使用集合的功能完成相关的操作
    集合：List集合：有序、可重复、有索引的容器 CRUD（Create, Read, Update, Delete）增查改删
        功能：
        增：add
            boolean add(E e); 将元素添加到集合的末尾
            void add(int index,E e); 根据索引添加，原索引的元素以及之后的元素会往后顺延
        删：remove
            E remove(int index); 根据索引删除元素，并返回被删除的元素，后面的元素会往前顺延
            boolean remove(Object o); 根据元素equals方法删除元素，删除满足条件的第一个元素，被删除的元素会往前顺延，并返回是否删除成功
        改：set
            E set(int index, E newElement); 将指定索引的元素修改为新元素，并返回旧元素
        查：get
            E get(int index);根据索引获取元素
        获取集合的元素个数：size
            int size();
 */
public class Test1 {
    public static void main(String[] args) {
        //1、创建集合对象
        ArrayList<String> list = new ArrayList<>();
        //2、往集合中添加元素
        list.add("甲");
        list.add("乙");
        list.add("丙");
        list.add("丁");
        list.add("戊");
        list.add("己");
        list.add("庚");

        //往甲乙中间加一个子
//        list.add(1, "子");
//        System.out.println(list);
        //删除索引为2的元素
//        String remove = list.remove(2);
//        System.out.println(remove);
        //删除己
//        boolean b = list.remove("己");
//        System.out.println(b);
        //将己改为丁
//        String oldElement = list.set(5, "丁");
//        System.out.println(oldElement);
        //获取甲
//        String element = list.get(0);
//        System.out.println(element);
        //获取集合的长度
        System.out.println(list.size());

//        list.set(0, "A");
//        System.out.println(list.get(0));
        System.out.println(list);
//        System.out.println(list.size());
    }
}
