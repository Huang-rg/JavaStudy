package cn.zc.polymorphic.demo3;

/*
    榨汁机：

 */
public class Test {
    public static void main(String[] args) {
        zhazhiji(new Apple());
        zhazhiji(new Orange());
        zhazhiji(new Peach());
    }

    public static void zhazhiji(Fruit fruit) {
        fruit.getJuice();
        System.out.println("放入神仙材料");
        System.out.println("准备");
    }

/*    public static void zhazhiji(Orange orange) {
        orange.getJuice();
        System.out.println("放入神仙材料");
        System.out.println("准备");
    }

    public static void zhazhiji(Apple apple) {
        apple.getJuice();
        System.out.println("放入神仙材料");
        System.out.println("准备");
    }*/
}
