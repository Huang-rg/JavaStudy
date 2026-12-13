package cn.ithrg.functionalreference.demo5;

import java.util.List;
import java.util.function.Function;

public class Test {
    public static void main(String[] args) {
        List<String> list = List.of("张三", "李四", "王五");

        // 引用别人参数构造
//        list.stream().map(s -> new User(s)).forEach(user -> System.out.println(user));
//        list.stream().map(User::new).forEach(user -> System.out.println(user));
        // 引入别人的实例方法
//        list.stream().map(User::new).forEach(System.out::println);

/*        List<Student> list1 = List.of(
                new Student("三三", 18),
                new Student("四四", 19),
                new Student("五五", 20)
        );
//        list1.stream().map(student -> student.getName()).forEach(System.out::println);println
        list1.stream().map(Student::getName).forEach(System.out::println);*/

        List<String> list2 = List.of("123", "234", "666");

/*        // 将String类型转成int类型，先用匿名内部类写出来
        list2.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return Integer.parseInt(s);
            }
        }).forEach(num -> System.out.println(num + 1));*/

//        list2.stream().map(s -> Integer.parseInt(s)).forEach(num -> System.out.println(num + 1));
        list2.stream().map(s -> Double.parseDouble(s)).forEach(num -> System.out.println(num + 1));

//        list2.stream().map(s -> Integer.parseInt(s)).forEach(System.out::println);

    }
}
