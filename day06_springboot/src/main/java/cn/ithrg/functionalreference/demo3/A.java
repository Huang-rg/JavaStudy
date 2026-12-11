package cn.ithrg.functionalreference.demo3;

import cn.ithrg.functionalreference.demo4.ErShouCheSeller;

//@FunctionalInterface // 表示这个接口是一个函数式接口——有且只能有一个抽象方法
public interface A {
    Student method(String name, int age);

    void test(ErShouCheSeller esc, String brand, String status, int price);
}
