package cn.itlz.interfacedemo.demo2;
/*
    目标：接口该如何使用？？？
    格式：
        定义一个类去实现（implements）接口
        public class 实现类 implements 接口名{
            // 重写接口中定义的所有的抽象方法
        }
 */
public class Test {
    public static void main(String[] args) {
        // 创建实现（AImpl）类的对象
        AImpl aImpl = new AImpl();
        aImpl.method();
    }
}
