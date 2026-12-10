package review.demo2;

/*
    public interface A{
        // 成员变量默认 public static final 修饰

        // 成员方法：默认被 public abstract 修饰
    }


    细节：
        private 和 abstract 是冲突的
        final 和 abstract 也是冲突的
    权限修饰符：
        作用：限制我们资源的访问权限
        public：       本类        本包        不同子类        不同包的无关类
        protected：    本类        本包        不同子类
        缺省：         本类        本包
        private：     本类
    常用：public、private
 */
import review.demo2.A;
public class Test {
    public static void main(String[] args) {
        A a = new A();
        a.publicMethod();
        a.protectedMethod();
        a.defaultMethod();
//        a.privateMethod();
    }
}
