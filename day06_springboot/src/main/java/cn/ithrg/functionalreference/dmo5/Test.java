package cn.ithrg.functionalreference.dmo5;

import java.util.List;
import java.util.function.Function;

public class Test {
    public static void main(String[] args) {
        List<String> list = List.of("张三", "李四", "王五");

        // 引用别人参数构造
//        list.stream().map(s -> new User(s)).forEach(user -> System.out.println(user));
//        list.stream().map(User::new).forEach(user -> System.out.println(user));
        list.stream().map(User::new).forEach(System.out::println);
    }
}
