package cn.itlz.fordemo;

/*
    目标: 掌握Java的for循环
    循环的作用: 重复执行某段代码
    for循环:循环执行区间是比较擅长的
    格式:
        for(初始化语句; 条件表达式; 步进语句 ){
            循环体语句;
        }
    执行流程:
        首先先执行初始化语句,然后会执行条件表达式,如果为false则整个循环结束
        如果为true,则执行循环体语句,然后执行步进语句,然后再执行条件表达式,如果为false则整个循环结束

快捷键:
    一百次循环:100.fori
 */
public class ForDemo {
    public static void main(String[] args) {
//        for(int i = 1; i <= 10; i++){
//            System.out.println(i + "\tHello World!");
//        }
//System.out.println("=============================");
//        for (int i = 0; i < 100; i++) {
//            System.out.println(i + "\t黄瑞刚真帅");
//        }
//System.out.println("=============================");
/*//        求1~100之间的和
//        我的思路:缺点是还没想出怎么只打印c...
        for (int a = 0, b = 0; a <= 100; a++) {
            int c = a + b;
            b = c;
        }
//        老师的:
//        1.定义求和变量默认值是0
        int sum = 0;
//        找出1~100之间的所有整数
        for (int i = 1; i <= 100; i++) {
//            将sum和i相加的结果赋值给sum
            sum += i;
        }
        System.out.println(sum);*/
/*//        求1~100之间的偶数和
        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            if (i % 2 == 0){
                sum += i;
            }
        }
        System.out.println(sum);*/

        //        求1~100之间的包含7,以及7的倍数的和
        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            if (i % 7 == 0){
                sum += i;
            }
        }
        System.out.println(sum);









    }
}
