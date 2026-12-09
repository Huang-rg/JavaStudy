package cn.itlz.whiledemo;
/*
    目标：掌握死循环和循环控制关键字的作用
    死循环：
        for(;;){
            System.out.println("死循环");
        }
        for(;true;){
        }
        推荐！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！
        while(true){
        }
           循环控制关键字：
            continue(了解)：跳过当次循环，继续执行下一次循环。
            break（掌握）
 */
public class DeadLoop  {
    public static void main(String[] args) {
//        while(true){
//            System.out.println("死循环");
//        }
        int count = 0;
        double paper = 0.0001;
        while (true) {
            paper *= 2;
            count += 1;
            if (paper > 8848)break;
        }
        System.out.println("需要" + count + "次折纸，纸张厚度是"  + "");




    }
}
