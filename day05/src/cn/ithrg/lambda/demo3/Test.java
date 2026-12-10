package cn.ithrg1.lambda.demo3;

/*
    接口的好处：

 */
public class Test {
    public static void main(String[] args) {
        demo1(new A() {
            @Override
            public void method(int i) {
                System.out.println(i);
                System.out.println("我爱黄瑞刚");
            }
        });

        demo1(new A() {
            @Override
            public void method(int i) {
                System.out.println(i);
                System.out.println("我爱AAAAAAAAAAAAA");
            }
        });
    }

    public static void demo1(A a) {
        for (int i = 1; i < 101; i++) {
            System.out.println("找寻真爱");
            if (i % 10 == 0){
                a.method(i);
            }
        }
    }

/*
    public static void demo2() {
        for (int i = 1; i < 101; i++) {
            System.out.println("找寻真爱");
            if (i % 10 == 0){
                System.out.println(i);
                System.out.println("我爱XXXXX");
            }
        }
    }
    public static void demo3() {
        for (int i = 1; i < 101; i++) {
            System.out.println("找寻真爱");
            if (i % 10 == 0){
                Scanner sc = new Scanner(System.in);
                int next  = sc.nextInt();
                System.out.println(next);
            }
        }
    }*/












}
