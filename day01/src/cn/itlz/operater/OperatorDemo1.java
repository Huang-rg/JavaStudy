package cn.itlz.operater;

/*
    目标：掌握Java的算数运算符
    符号：+ - * / %
    注意事项：
        1. / 取商：java中整数相除得到商，得到是整数，如果非要得到小数，必须有浮点数参与运算（至少有一个数是小数）
        2.+ :可以做加法，也可以做连接符。
            什么时候做连接符：只有当字符串参与+号运算才是做连接符(其他都是在做加法)，字符串和任何数据做连接结果都是字符串
        2. % 取余
    标识符：
        我们给类，变量，方法。。。起的名字我们称为标识符
        规则和规范
        规则：
            （1） 必须字母，数字，_，$，汉字也行不推荐
            （2） 不能以数字开头
            （3） 不能是Java关键字
        规范：
            （1） 类名，必须是大驼峰命名法，即每个单词的首字母大写。HelloWorld
            （2） 变量名，必须是小驼峰命名法，即第一个单词的首字母小写，后续单词的首字母大写。helloWorld --- emo->eM
            （3） 包名都是小写
    关键字：
        被Java赋予特殊含义的单词，不能作为标识符
* */
public class OperatorDemo1 {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        System.out.println("hrg" + (a + b));// 13
        System.out.println(a + b + "hrg");
        System.out.println(a - b);// 7
        System.out.println(a * b);// 30
        System.out.println(a / b);// 3
        System.out.println(a % b);// 1
//        =============================================
        System.out.println('a' + 10 + "hrg");
        System.out.println('a' + 'a' + "hrg");
        System.out.println("hrg" + 'a');
    }
}
