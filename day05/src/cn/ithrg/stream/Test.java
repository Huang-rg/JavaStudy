package cn.ithrg1.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

/*
    目标：理解stream的创建

    作用: 是jdk1.8出现的用于简化集合或数组的操作

    Stream：原来是个接口,但是里面有很多非静态方法，可以创建Stream接口的实现类对象

    学习方向：
        1、得到 Stream 流的对象
            单列集合转成Stream
                Stream<E> 集合.stream();
            数组转成Stream
                Stream<E> Arrays.stream(数组);
                Stream.of(元素1，元素2，元素3);
        2、使用Stream流的功能
            中间方法：
            终结方法：
                特点：Stream流调用完毕后，返回的不再是 Stream 对象，不能继续再使用返回的不再是 Stream 的功能
                void forEach(Consumer con); 遍历流中的元素
                long count(); 获取流中元素的个数
            转换方法
        注意事项：
            Stream主打就是简化集合或数组的操作，建议我们链式编程一战到底，Stream流只能被操作一次，不能重复操作
 */
public class Test {
    public static void main(String[] args) {
        List<List<Integer>> list = new ArrayList<>();
        list.add(List.of(1, 2, 3));
        list.add(List.of(4, 666, 6));
        list.add(List.of(7, 8, 9));

        //将流转成集合 ===> 流只能筛选元素,不能够添加元素
        List<List<Integer>> list1 = list.stream().toList();
//        list.stream().collect(Collectors.toList());

        //将流转成数组
//        Object[] array = list.stream().toArray();


    }

    private static void demo7() {
        //flatMap针对嵌套集合或者数组作用的
        //例子
        List<List<Integer>> list = new ArrayList<>();
        list.add(List.of(1, 2, 3));
        list.add(List.of(4, 666, 6));
        list.add(List.of(7, 8, 9));
        /*
         [
           [1, 2, 3],
           [4, 5, 6],
           [7, 8, 9]
        // [1, 2, 3, 4, 5, 6, 7, 8, 9]
         */
        System.out.println(list.stream().flatMap((Function<List<Integer>, Stream<Integer>>) integers -> integers.stream()).max((num1, num2) -> num1 - num2).get());
    }

    private static void demo6() {
        List<String> list = new ArrayList<>();

        list.add("123");
        list.add("456");
        list.add("789");
        list.add("111");
        list.add("222");
        list.add("333");
        list.add("444");

        //stream方法
        list.stream().map(s -> Integer.parseInt(s)).forEach(s -> System.out.println(s));


/*        //旧方法
        List<Integer> newList = new ArrayList<>();
        for (String s : list) {
            newList.add(Integer.parseInt(s));
        }
        System.out.println(newList);*/
    }

    private static void demo5() {
        //concat(); 连接两个流
        List<String> list = new ArrayList<>();
        list.add("张三");
//        list.add("李四");
//        list.add("王五");
        list.add("王大锤");
        list.add("王大一");
        list.add("王大二");
        list.add("张三丰");

//        list.stream().filter(s -> s.length() < 2);
//        list.stream().filter(s -> s.startsWith("张"));

        Stream.concat(
                list.stream().filter(s -> s.length() <= 2),
                list.stream().filter(s -> s.startsWith("张"))
        ).forEach(s -> System.out.println(s));
    }

    private static void demo4() {
        //中间方法
        List<String> list = new ArrayList<>();
        list.add("2张三");
        list.add("3李四");
        list.add("1王五");
        list.add("7王大锤");
        list.add("12王大锤");
        list.add("11王大锤");

        // Stream<R> filter(Predicate predicate)
//        list.stream().filter(s -> s.length() == 2).forEach(s -> System.out.println(s));

        //limit
//        list.stream().limit(2).forEach(s -> System.out.println(s));

        //跳过流中的第1个元素，即从第二个元素开始遍历
//        list.stream().skip(1).forEach(s -> System.out.println(s));
//        List<String> strings = list.subList(2, list.size());
//        System.out.println(strings);
        //distinct() -> hash去重，和equals和hash值都有关系！！！
//        list.stream().distinct().forEach(s -> System.out.println(s));

        //sorted() -> 排序
//        list.stream().sorted().forEach(s -> System.out.println(s));
        list.stream().sorted((o1, o2) -> o1.length() - o2.length()).forEach(s -> System.out.println(s));
    }

    private static void demo3() {
        //1、通过集合得到Stream流
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("李四");
        list.add("王五");

        Stream<String> stream = list.stream();
        //终结方法
//        void forEach(Consumer con); 遍历流中的元素
        //stream.forEach(s -> System.out.println(s));
//        long count(); 获取流中元素的个数
        //System.out.println(stream.count());
        stream.forEach(s -> System.out.println(s));
        System.out.println(list.stream().count());
    }

    private static void demo2() {
        String[] name = {"张三", "李四", "王五"};
        Stream<String> stream = Arrays.stream(name);

        Stream.of("张三", "李四", "王五");
    }

    private static void demo1() {
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("李四");
        list.add("王五");

        //将集合转成Stream流
        Stream<String> stream = list.stream();
    }
}
