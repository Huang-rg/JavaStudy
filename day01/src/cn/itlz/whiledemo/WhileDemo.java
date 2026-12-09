package cn.itlz.whiledemo;

/*
    目标: 掌握Java的while的使用
    作用:重复执行一段代码
    格式:
        初始化语句:
        while(条件表达式){
            循环体语句;
            步进语句;
        }
    执行流程:
        首先先执行初始化语句,然后会执行条件表达式,如果为false则整个循环结束
        如果为true,则执行循环体语句,然后执行步进语句,然后再执行条件表达式,如果为false则整个循环结束
 */
public class WhileDemo {
    public static void main(String[] args) {

/*        int sum = 0;
        int i = 1;
        while(i <= 100){
            sum += i;
            i++;
        }

        System.out.println(sum);*/

        int sum = 0;
        int i = 1;
        while (i <= 100) {
/*          if (i % 7 == 0){
                sum += i;
            }*/
//          老师的if:
            if (i % 7 == 0 || i % 10 == 7 || i / 10 == 7) {
                sum += i;
            }

            i++;
        }

        System.out.println(sum);


    }
}
