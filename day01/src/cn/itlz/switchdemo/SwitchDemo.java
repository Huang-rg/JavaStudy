package cn.itlz.switchdemo;
/*
    目标:掌握Java的switch语句的使用
    语法:
    switch(表达式){
        case 值1:
            语句体1;
            break;
        case 值2:
            语句体2;
            break;
        ...
        default:
            语句体n;
            break;
    }
    执行流程:
        拿着表达式依次从上到下和case后面的值进行匹配, 一旦匹配成功, 则执行对应的语句体, 遇到break整个switch语句就是
        如果没有遇到break, 则穿透, 接着执行接下来的所有语句体, 直到遇到break才会结束
    注意事项:
        (1) case的值不能重复
        (2) switch(表达式) 只能是 byte, short, char, int, String, 枚举 这些类型, 其他类型不支持...
        (3) 如果没有break, 则会穿透
        (4) 多个值可以设置为一组,利用穿透,还是很恶心
        (5) jdk12的时候出现的switch的新语法格式
            switch(表达式){
                case 值1, 值2, 值3 ... ->{
                    语句体;
                }
                case 值4, 值5, 值6 ... ->{
                    语句体;
                }
                ...
                default ->{
                    语句体;
                }
            }
 */
public class SwitchDemo {
    public static void main(String[] args) {
        int month = 12;
        // 更简化版
        switch (month){
            case 6, 7, 8 -> System.out.println("夏季");
            case 9, 10, 11 -> System.out.println("秋季");
            case 12, 1, 2 -> System.out.println("冬季");
            case 3, 4, 5 -> System.out.println("春季");
            default -> System.out.println("输入的月份有误");
        }


//        switch (month){
//            case 6, 7, 8 -> {
//                System.out.println("夏季");
//            }
//            case 9, 10, 11 -> {
//                System.out.println("秋季");
//            }
//            case 12, 1, 2 -> {
//                System.out.println("冬季");
//            }
//            case 3, 4, 5 -> {
//                System.out.println("春季");
//            }
//            default -> {
//                System.out.println("输入的月份有误");
//            }
//        }

//        switch (month){
//            case 1:
//            case 2:
//                System.out.println("冬季");
//                break;
//            case 3:
//            case 4:
//            case 5:
//                System.out.println("春季");
//                break;
//            case 6:
//                System.out.println("夏季");
//                break;
//            case 7:
//                System.out.println("夏季");
//                break;
//            case 8:
//                System.out.println("夏季");
//                break;
//            case 9:
//                System.out.println("秋季");
//                break;
//            case 10:
//                System.out.println("秋季");
//                break;
//            case 11:
//                System.out.println("冬季");
//                break;
//            case 12:
//                System.out.println("冬季");
//                break;
//            default:
//                System.out.println("输入的月份有误");
//                break;
//        }
    }
}
