package cn.itlz.base;
/*
    目标：学会java的变量的定义格式
    语法格式：
        数据类型 变量名 = 数据;
    数据类型：Java是！！！强类型！！！语句，在定义变量的时候必须规定存储数据的类型
        分类
            基本数据类型：
                1、整数：byte（一个字节，二的八次方） short（两个字节） int（四个字节） long（八个字节）
                        一个字节其实由8个二进制构成：-128 ~ 127
                        short：两个字节：-32768 ~ 32767（公式：-2^{n-1} ~ 2^{n-1}-1，n=16）
                        int: 四个字节：-2147483648 ~ 2147483647（公式：-2^{n-1} ~ 2^{n-1}-1，n=32）
                2、小数（浮点）：float（四个字节） double（八个字节）
                3、字符：char（两个字节）：存储单个字符
                4、布尔：boolean（一个字节）：存储单个逻辑值 true， false
            引用数据类型：
                类、接口、数组
*/
public class VariableDemo {
    public static void main(String[] args) {
//        1.定义一个变量存储整数
        byte b = -1;
        short s = 32767;
        int i = 2147483647;
//        存储的整数过大必须加上L进行修饰，防止写错！！！
        long l = 2147483648L;
//        2.定义变量存储小数
//        小数默认应该采用双精度double容器存储,如果非要使用float储存,需要加F,小f也行.但是不推荐!!!
        float f = 3.14F;
        double d = 3.14;
//        3.定义变量存储字符
//        必须使用单引号引起来,有且只能有一个字符
        char c = '黄';
//        在Java中\代表转义字符,可以将字符转义成其他单个字符.
        char c1 = '\t';
//        System.out.println(c + ", " + c1 + ", " + c);
//        4.定义变量存储boolean类型
        boolean b1 = true;
        boolean b2 = false;
//        System.out.println(b1 + ", " + b2);

//VariableDemo1==============================================================================VariableDemo1
//        1.
        String str = "Hello, World!";
        System.out.println(str);
        double d1 = 3.14;
//VariableDemo1==============================================================================VariableDemo1
//1.变量必须先定义在使用
//System.out.println(age);
//2.变量只能存储对应类型的数据，不能存储其他数据!!!!
//int age = "梅军建";
//3.变量可以先定义后赋值，但是在使用前必须保证有数据才能使用
//int age;
//age = 10;
//System.out.println(age);
//4.在同一个范围内不能出现同名的变量
        int age = 10;
//int age = 20;
        System.out.println(age);
//5.变量只能在其所属的{}范围内才有效，否则无效
//{
//    int a = 20;
//}
//System.out.println(a);
//VariableDemo1==============================================================================VariableDemo1
    }
}
