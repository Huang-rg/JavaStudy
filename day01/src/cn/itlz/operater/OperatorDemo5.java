package cn.itlz.operater;

/*
    目标:掌握Java的逻辑运算符
    符号:
        &: 并且, 有false则false.逻辑与
        |: 或者, 有true则true.逻辑或
        ^: 相同则false,不同则true.逻辑异或
    重点:
        !:取反, true则false, false则true.逻辑非
        &&: 有短路效果,左边false,右边不执行,效率比较高,开发中使用这个
        ||: 有短路效果,左边true,右边不执行,效率比较高,开发中使用这个
 */
public class OperatorDemo5 {
    public static void main(String[] args) {
        int a = 10;//16
        int b = 20;//23
        System.out.println(a++ > 10 && b++ >= 20);//false
        System.out.println(a++ > 10 & b++ >= 20);//true
        System.out.println(a++ > 10 || b++ >= 20);//true
        System.out.println(a++ > 10 | b++ >= 20);//true
        System.out.println(a++ > 10 ^ b++ >= 20);//false
        System.out.println(!(a++ > 10));//false
        System.out.println(b);//
    }
}
