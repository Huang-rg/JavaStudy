package cn.itlz.operater;

/*
    目标：掌握Java的赋值运算符
    =
    扩展：
    +=, -=, *=, /=, %=, &=, |=, ^=, >>=, <<=, >>>=

 */
public class OperatorDemo3 {
    public static void main(String[] args) {
//        将10赋值给一个名字时a的int类型的变量
        int a = 10;
//        扩展运算符
        a += 5; // a = (目标类型)(a + 5);       做了强转
        System.out.println(a);
    }
}
