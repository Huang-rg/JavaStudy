package cn.itlz.oop.demo1;

public class OOPDemo {
    public static void main(String[] args) {
//        alt + ctrl + M 可以将代码独立抽取到其他方法中。
//        Singer singer = new Singer();
//        singer.name = "张学友";
//        singer.sing("忘情水");
        demo2();

    }

    public static void demo2() {
        Student student = new Student();
        student.name = "红人馆";
        student.study("张三");

        Student student1 = new Student();
        student1.name = "黄瑞刚";
        student1.study("红人馆");
    }

    private static void demo1() {
/*        //1.创建Phone对象

        Phone phone1 = new Phone();
        phone1.brand = "华为荣耀win";
        phone1.color = "白色";
        phone1.size = 5.5;
        phone1.batteryCapacity = 10000;

        Phone phone2 = new Phone();
        phone2.brand = "小米";
        phone2.color = "蓝色";
        phone2.size = 5.0;
        phone2.batteryCapacity = 5000;

        Phone phone3 = new Phone();
        phone3.brand = "苹果";
        phone3.color = "黑色";
        phone3.size = 4.5;
        phone3.batteryCapacity = 4000;

        System.out.println(phone2.brand);*/
    }
}
