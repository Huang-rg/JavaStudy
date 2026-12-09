package cn.itlz.method;
/*
    目标：理解方法的定义格式
    格式：
        修饰符 返回值类型 方法名(参数列表){
            方法体;
            return 返回值;
        }
        修饰符：public static
        返回值类型：方法产生的返回值的数据类型，告知方法调用者应该采用该类型的变量装方法运算结果
        方法名：给方法起的标识符，结合小驼峰命名。
        参数列表：本质上就是定义了变量接受调用者给定的数据，可以提高方法的灵活性
        方法体：功能的主体代码
        return：（1）结束方法（2）将返回值带给调用者
        返回值：方法的运算结果
    注意事项：
        (1) 方法定义完毕不会自动执行，必须调用才会执行
        (2) 方法可以没有返回值类型，需要使用void关键字代表没有返回值类型
        (3) 没有返回值类型，也不能出现返回值，===> 返回值类型和返回值必须对应才行（成对出现）
    如何调用方法呢？
        无返回值无参数的方法：
            方法名（）；
        有返回值无参数的方法：
            返回值类型 变量名 = 方法名（）；
 */
public class MethodDemo {
    public static void main(String[] args) {
//        调用无返回值无参数的方法
        method();
//        调用有返回值无参数的方法
        int a = method2();
//        会把10返回给a
        System.out.println(a);
    }
    public static int method2() {
        return 10;
    }
    public static void method() {
        System.out.println("我是一个新定义的方法");
    }



}
