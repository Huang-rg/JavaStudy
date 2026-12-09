package cn.itlz.oop.demo8;

public class Zi extends Fu {
    int ziNum = 20;
    int a = 30;

    public void ziMethod() {
        int num = 30;
        int a = 40;

        System.out.println(fuNum);
        System.out.println(ziNum);
        System.out.println(num);
        System.out.println("=====");
        System.out.println(a);
        System.out.println(this.a);
        System.out.println(super.a);
        System.out.println("=====");

        super.fuMethod();
        System.out.println("====================");

        this.toString();
    }
}