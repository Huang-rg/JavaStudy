package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
    目标：理解每一个遍历方式的使用注意事项
        1、普通for ---> 要求必须有索引的集合才能使用
            遍历删除的时候记得手动将索引回退！！！
        2、迭代器 --->
            在使用迭代器遍历集合的时候不能采用集合的方法对集合进行增删的操作。
            迭代器如何删除呢？采用迭代器的方法进行删除
        3、增强for ---> 底层采用的是迭代器，迭代器的注意事项他都有
            由于他是迭代器的简化书写，看不到迭代器对象，所以不能遍历删除
        4、forEach ---> 底层采用的是增强for，增强for的缺点他都有
 */
public class Test3 {
    public static void main(String[] args) {
        demo1();
    }

    private static void demo4() {
        List<String> list = new ArrayList<>();

        list.add("红人馆");
        list.add("张三");
        list.add("李四");
        list.add("王五");

        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            if (s.length() < 3){
                list.remove(s);
                i--;
            }
        }
        System.out.println(list);
    }

    private static void demo3() {
        List<String> list = new ArrayList<>();

        list.add("红人馆");
        list.add("张三");
        list.add("李四");
        list.add("王五");

        list.forEach(s -> {
            if (s.length() < 3){
                list.remove(s);
            }
        });
    }

    private static void demo2() {
        List<String> list = new ArrayList<>();
        list.add("红人馆");
        list.add("张三");
        list.add("李四");
        list.add("王五");

        for (String s : list) {
            if (s.length() < 3){
                list.remove(s);
            }
        }
    }

    private static void demo1() {
        List<String> list = new ArrayList<>();

        list.add("红人馆");
        list.add("张三");
        list.add("李四");
        list.add("王五");

        //获取迭代器对象
        Iterator<String> iterator = list.iterator();
        //通过迭代器的方法 boolean hasNext() 和 E next()
        while (iterator.hasNext()) {
            String name = iterator.next();
            //名字长度小于三都要被删除
            if (name.length() < 3) {
//                iterator.remove();//迭代器这样就可以
                list.remove(name);//list方法就不行
            }
        }
        System.out.println(list);
    }
}
