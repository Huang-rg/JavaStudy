package cn.itlz.method;

/*
    方法的注意事项：
        1.方法重载
            概念：在同一个类中，方法名相同，参数列表不同（参数类型不同，参数个数不同，参数顺序不同），与返回值类型无关。
            好处：将同一类中具有相同功能的方法名统一（可以将同一类方法规定相同的方法名），降低调用者的使用压力和记忆压力。
        小结：
            参数列表不同：
                （1）个数不同
                （2）类型不同，跟参数名无关。
 */
public class MethodDemo2 {


    public static void main(String[] args) {
        int result = sum(10, 20);
        sum(10.1, 20.2, 30.3);
//        System.out.println(result);
    }
    public static int sum(int a, int b) {
        return a + b;
    }

    public static double sum(double a, double b, double c) {
        System.out.println("double");
        return (a + b + c);
    }
}
