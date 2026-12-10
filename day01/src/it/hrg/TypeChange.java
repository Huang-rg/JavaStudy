package it.hrg;
/*
    目标：
        掌握Java的类型转换
    结论：
        所有编程语言，不同类型的数据是不能直接运算的
    分类：
        自动类型转换：
            小数据类型和大数据类型进行运算，小数据类型先转成大类型，然后再运算，这个是自发的！！！
            注意事项：byte，short，char只要参与数学有关的运算都会无条件提升成int类型然后再运算
            byte，short，char ---> int ---> long ---> float ---> double
        强制类型转换：

        码表：ASCII码表 American Standard Code for Information Interchange
        65 ---> A
        97 ---> a
* */
public class TypeChange {
    public static void main(String[] args) {
//        定义整数的变量10
        byte a = 2;
//        定义整数的变量20
        int b = 3;
/*      a:                           00000010
        b:00000000 00000000 00000000 00000011
        =====================================
        a:                           00000010
        b:00000000 00000000 00000000 00000011
        =====================================
    a + b:00000000 00000000 00000000 00000101 = 5
                  1 * 2^2 + 0 * 2^1 + 1 * 2^0 = 5
* */
        byte aa = 10;
        byte bb = 90;
        int cc = aa + bb;
        float cc1 = aa + bb;

        char c = 'A';

        System.out.println(c + 0);
    }
}
