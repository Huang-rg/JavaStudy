package cn.itlz.interfacedemo.demo3;

public class Cat extends Animal {
    public Cat() {
    }

    public Cat(String breed, String color) {
        super(breed, color);
    }

    @Override
    public void eat() {
        System.out.println("品种是" + getBreed() + "，颜色是" + getColor() + "的猫在吃鱼");
    }
}
