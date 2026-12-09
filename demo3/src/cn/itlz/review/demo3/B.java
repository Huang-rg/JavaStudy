package review.demo3;

import review.demo2.A;

public class B extends A {
    public void method() {
        super.publicMethod();
        super.protectedMethod();
//        super.defaultMethod();
//        super.privateMethod();
    }
}
