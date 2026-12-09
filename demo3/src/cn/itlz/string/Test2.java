package cn.itlz.string;


public class Test2 {
    public static void main(String[] args) {
        demo4();
    }

    private static void demo4() {
        StringBuilder sb = new StringBuilder("aaa");
        sb.append("bbb");
        System.out.println(sb.toString());
    }

    private static void demo3() {
        long begin = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sb.append("我爱黄瑞刚").append(i);
//            System.out.println(sb.toString());
        }
        long end = System.currentTimeMillis();
        System.out.println(sb.length());
        System.out.println("耗时：" + (end - begin));
    }

    private static void demo2() {
        long begin = System.currentTimeMillis();
        String s = "";
        for (int i = 0; i < 1000000; i++) {
            s += "我爱黄瑞刚" + i;
        }
        long end = System.currentTimeMillis();
        System.out.println(s.length());
        System.out.println("耗时：" + (end - begin));
    }

    private static void demo1() {
        String s1 = "aaa";
        s1 += "bbb";
        System.out.println(s1);
    }
}
