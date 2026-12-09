package cn.itlz.ifdemo;
/*
    目标:掌握Java的if语句的使用
    格式:
第一种:单条件
            if(条件表达式){
            语句体
        }
        执行流程:
            首先执行条件表达式,如果结果为true,则执行语句体,否则不执行语句体
第二种:双条件
            if(条件表达式){
            语句体1
        }else{
            语句体2
        }
        执行流程:
            首先执行条件表达式,如果结果为true,则执行语句体1,否则执行else的语句体2
第三种:多条件
            if(条件表达式1){
            语句体1
        }else if(条件表达式2){
            语句体2
        }else{
            语句体3
        }
        执行流程:
            首先执行条件表达式1,如果结果为true,则执行语句体1,整个if语句体结束
            如果为false则执行条件表达式2,如果结果为true,则执行语句体2,整个if语句体结束
            如果为false则执行条件表达式3,如果结果为true,则执行语句体3,整个if语句体结束
            只有当所有的条件表达式都不满足的时候才会执行
            else的语句体n
 */
public class ifDemo1 {
    public static void main(String[] args) {
        int age = 100;
        int age1 = 18;
        // 单条件
//        if (age >= 18){
//            System.out.println("是成年人");
//        }
//        System.out.println("==============");
        // 双条件
//        if (age >= 18){
//            System.out.println("是成年人");
//        }else{
//            System.out.println("不是成年人");
//        }
        // 多条件
        if (age > 0 && age < 10){
            System.out.println("是小孩");
        }else if (age >= 10 && age < 18){
            System.out.println("是青少年");
        } else if (age >= 18 && age < 65) {
            System.out.println("是成人");
        }else if (age >= 65 && age <= 200){
            System.out.println("是老年人");
        }else{
            System.out.println("输入的年龄有误");
        }


    }
}
