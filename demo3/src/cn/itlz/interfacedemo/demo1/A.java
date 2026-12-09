package cn.itlz.interfacedemo.demo1;

public interface A {
    // 属性:1、属性定义的时候必须赋值 2、居然采用接口名访问，默认被static修饰
    public static int age = 18;
    // 行为
    public abstract void method();
}
