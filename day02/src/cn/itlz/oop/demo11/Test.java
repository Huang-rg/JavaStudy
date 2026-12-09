package cn.itlz.oop.demo11;

/*
    目标:
        理解static修饰成员变量的特点
    结论:成员变量一旦被static修饰,那么这个变量随着类的字节码的加载而加载,在堆中的静态区中初始化,而且只会初始化一次数据
        被这个类的所有的对象所共享,支持 "类名.静态变量" 的访问
    使用场景:
        不要滥用,只有当你的数据是给所有的对象共享的时候,才使用static修饰

 */
public class Test {
    public static void main(String[] args) {
        Student.country = "中国";

        Student s1 = new Student();
        s1.name = "张三";
        Student s2 = new Student();
        s2.name = "李四";
        System.out.println(s1.country);
        System.out.println(s2.country);
/*        Student.name = "张三";
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        s1.name = "hrg";
        System.out.println(s1.name);
        System.out.println(s2.name);
        System.out.println(s3.name);*/
    }
}
