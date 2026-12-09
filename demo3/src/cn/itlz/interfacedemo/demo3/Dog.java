package cn.itlz.interfacedemo.demo3;

public class Dog extends Animal implements Swim{
    public Dog() {
    }

    public Dog(String breed, String color) {
        super(breed, color);
    }

    @Override
    public void eat() {
        System.out.println("品种是" + getBreed() + "，颜色是" + getColor() + "的狗在吃骨头");
    }
    public void swim() {
        System.out.println("品种是" + getBreed() + "，颜色是" + getColor() + "的狗在狗刨");
    }
}
