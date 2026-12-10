package oop.demo11;
/*
    目标：
        理解static修饰成员变量的特点
    结论：
        成员变量一旦被static修饰，那么这个变量随着类的字节码的加载而加载，在堆中的静态区中初始化，而且只会初始化一次数据。
        这个数据还有个特点就是被这个类的所有对象所共享。支持 "类名.静态变量" 的访问
    使用场景：
        不要滥用，只有当你的数据是给所有对象所共享的时候你再使用，否则请不要用！！！
 */
public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "甲";
        s1.nationality = "中国";
        Student s2 = new Student();
        s2.name = "乙";
        System.out.println(s2.nationality);

    }

/*
        Student.name = "张三";
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s2.name = "2";
        System.out.println(s1.name);
        System.out.println(s2.name);
        System.out.println(s3.name);
    */
}
