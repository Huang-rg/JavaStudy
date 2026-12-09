package cn.itlz.oop.demo9;
/*
    目标:
        理解子类构造函数的特点
    结论:
        1.子类构造函数的第一行如果没有显示调用父类的构造,则系统会默认采用super()方法调用父类的无参构造函数
        2.子类构造函数的第一行如果显示调用父类的构造,则系统不会默认采用super()方法调用父类的无参构造函数
    问题:
        为啥子类非要访问父类的构造函数呢?
            因为只有构造函数才能将数据加载到堆中进行初始化,而在继承体系下,子类可以访问父类的数据,
            我们必须保证父类的数据也在堆中初始化好后子类才能访问父类的数据,因此子类必须访问父类的构造函数
        如果父类没有无参构造函数,则子类必须手动访问父类的有参构造才行!!!

 */
public class Test {
    public static void main(String[] args) {
        // 创建子类对象
        Zi zi = new Zi();

        System.out.println(zi.fuNum);
        System.out.println(zi.ziNum);
    }
}
