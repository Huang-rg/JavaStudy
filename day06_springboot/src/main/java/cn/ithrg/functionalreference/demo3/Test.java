package cn.ithrg.functionalreference.demo3;

/*
    概念：方法引用
    简化lambda的书写
    作用：创建函数式接口的子类对象
    理念：当我们对函数式接口的抽象方法重写时，发现其他地方由我们钟意的方法，
        我们可以引入别人的方法体作为自己的方法体
    偷法：
        （1）偷别人的实例方法
            对象::实例方法
        （2）偷别人的静态方法
            类名::静态方法
        （3）偷别人的构造方法
            类名::new
        （4）偷别人的的特殊方法
 */
public class Test {
    public static void main(String[] args) {
/*        A a = new A() {
            @Override
            public Student method(String name, int age) {
                return new Student(name, age);
            }
        };

        A a2 = (name, age) -> new Student(name, age);
        A a3 = Student::new;

        Student stu = a3.method("张三", 18);
        System.out.println(stu);*/
    }
}
