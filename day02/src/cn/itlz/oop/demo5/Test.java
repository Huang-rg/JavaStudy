package cn.itlz.oop.demo5;

/*
    目标：理解并掌握继承的注意事项
    （1）java继承的特点：只支持单继承，不支持多继承，但是可以多层继承。也就是说，可以继承爸爸，但爸爸还有爸爸
        为啥？因为子类如果没有内容的话，会去访问父类中的内容，如果有两个父类的话，两个父类冲突的内容没法解决。。
    (2) 当子类和父类内容冲突的时候，遵循的原则是就近原则。
 */
public class Test {
    public static void main(String[] args) {
        Zi zi = new Zi();
        zi.method1();
    }
}
