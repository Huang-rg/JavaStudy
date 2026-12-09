package cn.itlz.interfacedemo.demo3;

public abstract class Animal {
    // 属性
    private String breed;
    private String color;

    // 行为：吃饭
    public abstract void eat();

    // 构造方法
    public Animal() {
    }
    public Animal(String breed, String color) {
        this.breed = breed;
        this.color = color;
    }

    // set、get方法
    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
