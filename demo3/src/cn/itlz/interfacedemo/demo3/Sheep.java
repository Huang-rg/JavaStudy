package cn.itlz.interfacedemo.demo3;

public class Sheep extends Animal {
    // 属性 -> 继承了父类的属性，自己暂时没有特有的属性那么就记得要考虑！！！构造函数！！！的问题
    public Sheep() {
    }

    public Sheep(String breed, String color) {
        super(breed, color);
    }
    // 行为
    @Override
    public void eat() {
        System.out.println("品种是" + getBreed() + "，颜色是" + getColor() + "的羊吃草");
    }
}
