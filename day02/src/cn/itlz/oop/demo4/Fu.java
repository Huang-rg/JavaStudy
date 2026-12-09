package cn.itlz.oop.demo4;

public class Fu {

    //共性的内容
    int fuNum = 10;
    private int fuNum1 = 20;

    public int getFuNum1() {
        return fuNum1;
    }

    public int setFuNum1(int fuNum1) {
        this.fuNum1 = fuNum1;
        return fuNum1;
    }

    public void fuMethod(){
        System.out.println("父类的方法");
    }
}
