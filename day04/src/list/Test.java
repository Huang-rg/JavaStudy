package list;

import java.util.ArrayList;

/*
    目标：掌握ArrayList集合的创建
    构造：
        ArrayList<E>();// 创建一个空的集合
    功能：
        void add(E e); 添加元素
    泛型：未知类型，可以让使用者确定类型，我们在创建集合的时候，可以规定集合中存储的数据类型（只有有泛型的才能这样确定类型）
        例如：
            ArrayList<String> list = new ArrayList<String>(); // 创建一个存储字符串的集合
            ArrayList<String> list = new ArrayList<>();
            ArrayList<String> list = new ArrayList();
        注意事项：
            1、遇到泛型，我们如果不确定，则会被jvm默认确定成Object类型
            2、泛型只能确定成引用数据类型，不能确定成基本数据类型
        扩展：我要存储基本数据类型咋办？？？
            如果非要存储基本数据类型，我们必须规定成基本数据类型对应的引用数据类型
            像这种基本数据类型对应的引用数据类型称为包装类：
            分类：
            int ===> Integer
            char ===> Character
            byte ===> Byte
            short ===> Short
            long ===> Long
            float ===> Float
            double ===> Double
            boolean ===> Boolean
        包装可以看成基本数据类型来使用，但是还是有区别的
            区别：
                1、包装类毕竟是引用类型，可以存储null值，但是基本数据类型不能存储null值
                2、包装类毕竟是引用类型，它里面有将字符串类型的数据转成基本数据类型的功能
                    static xxx parseXxx(String data);
                    int Integer.parseInt(String num);
                    byte Byte.parseByte(String num);
                    long Long.parseLong(String num);
                    ...
 */
public class Test {
    public static void main(String[] args) {
        demo1();
    }

    private static void demo2() {
        String s1 = "1123,12,3,123,12,312,2";
        //1、利用字符串的split切割，按照逗号切割。 ===> String[] number;
        String[] arr = s1.split(",");
        //2、定义求和变量int sum = 0;
        int num = 0;
        //3、将String类型的数字转成int类型，然后再跟求和变量进行运算
        for (String s : arr) {
            int each = Integer.parseInt(s);
            num += each;
        }
        System.out.println(num);
    }

    private static void demo1() {
        Integer i = null;
        System.out.println(i);

        // 1.创建集合对象
        ArrayList<Integer> list = new ArrayList();
        // 2.往集合中存储内容
        list.add(1);
        list.add(1);
        list.add(1);
        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println(list);
    }
}
