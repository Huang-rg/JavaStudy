package cn.itlz.interfacedemo.demo3;

public class Frog extends Animal implements Swim{

    public Frog() {
    }

    public Frog(String breed, String color) {
        super(breed, color);
    }

    @Override
    public void eat() {
        System.out.println("品种是" + getBreed() + "，颜色是" + getColor() + "的青蛙吃虫子");
    }
    public void swim() {
        System.out.println("品种是" + getBreed() + "，颜色是" + getColor() + "的青蛙在游泳");
    }
}
