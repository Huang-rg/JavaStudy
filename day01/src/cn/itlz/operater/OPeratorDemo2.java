package cn.itlz.operater;

/*
    目标：
        掌握自增自减运算符
        ++：对变量进行+1操作
        --：对变量进行-1操作
    注意事项：
        ++，--可以放在变量前或后
        前：变量先自增或自减，然后再取出变量的值做其他运算
        后：先取出变量的值做其他运算，然后再对变量进行自增或自减
    面试题：
        int a = 10;
            a = a++;
        先取值，再自增，再赋值。。。

*/
public class OPeratorDemo2 {
    public static void main(String[] args) {
//        int a = 10;
//        a++;// a = (a的类型)(a + 1);隐含了强制类型转换
//        System.out.println(a);
//        int b = 10;
//        int c = ++b + b++;
        //      11  + 11
        /*
            先将式子的变量都变成字面量，然后通过先乘除后加减的规则
        */
//        System.out.println(b);// 12
//        System.out.println(c);// 22
        int a = 10;//12
        int b = a-- + ++a;//10 + 10 =20--->18
        int c = a++ * b-- + a++ / b--;//10 * 20 + 11 / 19

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
