package review.demo3;

import review.demo2.A;

/*
    java中导包原则：
    只有在java.lang以及本包下的使用的时候不需要强制导入，否则必须先导入才能使用
 */
public class Test {
    public static void main(String[] args) {
        A a = new A();
        a.publicMethod();
//        a.protectedMethod();
//        a.defaultMethod();
//        a.privateMethod();
    }
}
