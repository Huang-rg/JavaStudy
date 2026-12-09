package cn.itlz.oop.demo3;

/*
    目标：掌握并理解构造函数的作用

    public class 类名 {
    //属性

    //行为

    //构造方法
    }
    构造函数:用来给属性在堆中初始化的语法格式.
        格式:
            修饰符 类名(参数列表) {
                构造函数的函数体(也叫方法体\代码块)
            }
        创建对象:
            类名 变量名 = new 构造函数名(对参数赋值);
     注意事项:
        (1) 构造函数名必须和类名完全一致,大小写都要一致
        (2) 构造函数没有返回值类型,连void都不能写
        (3) 构造函数可以重载
        (4) 我们定义完类后,如果没有给定任何构造函数，那么系统会赠送无参构造
            public 类名(){}
        (5) 我们一旦手动设定了构造函数,那么系统将不再赠送无参构造.
     总结:
        以后定义的规范(JavaBean)
        1.类必须是public修饰
        2.成员变量必须是private修饰,提供setter和getter方法
        3.必须有无参构造函数(建议给出满参构造)
     焚诀:
        右键 -> generate -> constructor -> ctrl + a
 */
public class OOPDemo {
    public static void main(String[] args) {
        Student1 student1 = new Student1("黄瑞刚", 18, "男", 180, 60, "2004-08-18", "广州城市理工学院", "数据科学与大数据技术", "本科", "202310139153", "中国", "18815809998", "2239265777@qq.com");

//        student1.setName("黄瑞刚");
//        student1.setAge(18);
//        student1.setGender("男");

    }
}
