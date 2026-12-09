package cn.itlz.oop.demo7;

/*
    目标：方法重写的案例，万类的祖宗
    注意事项：
        当我们定义一个类没有显示继承任何类的情况下，就默认继承Object类
    Object 中的常见的功能(现在讲这两个比较重要的功能)：
        String toString() 返回对象的字符串表示形式。(打印对象)
            默认Object中将带@符号的hash地址展示出来了,我们不想看到地址,可以对该方法进行重写
            右键 --> generate --> toString --> 选中所有属性
        boolean equals(Object obj) 指示一些其他对象是否等于此。（比较对象）
            默认是使用==比较，如果我们对该方法不满意，我们可以对方法进行重写
            右键 --> generate --> equals % hashcode
            子类重写后，子类再次调用 equals 比较的就是!!!内容!!!而不是地址值
    ==：如果比较基本数据类型那么比较的是数值，如果比较引用数据类型那么比较的是地址值
        如果想要比较内容的话，请使用Object中的equals方法
 */
public class Test {
    public static void main(String[] args) {
        Student student = new Student("黄瑞刚", 22);
        System.out.println(student);

    }

    private static void demo1() {
        Student student1 = new Student("黄瑞刚", 22);
        Student student2 = new Student("黄瑞刚", 22);

        System.out.println(student2);
        System.out.println(student1);
        System.out.println(student1.equals(student2));
        System.out.println(student1 == student2);
    }
}
