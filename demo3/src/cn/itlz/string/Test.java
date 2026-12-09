package cn.itlz.string;

/*
    目标：掌握String的对象的创建以及常见的功能
    作用：String是一个不可改变的字符序列，存储字符和操作字符串的类。
    学习方向：
        （1）、学会创建字符串对象
            构造：
                String()
                String(String str)
                String(byte[] bytes) 有用，将字节数组转成字符串
                String(char[] value) 有用，将字符数组转成字符串
            常量方式：
                String s = "hello";     常用，非常推荐

        （2）、使用字符串的功能解决问题
 */
public class Test {
    public static void main(String[] args) {
        demo2();
    }

    private static void demo3() {
        String str = "HelloWorld";

        System.out.println("原始字符串: " + str);
        System.out.println("======================================");

        // 1. substring(int beginIndex, int endIndex) - 包前不包后
        // 截取从索引0开始，到索引5结束（包含0，不包含5）
        String sub1 = str.substring(0, 5);
        System.out.println("1. substring(0, 5) 结果: " + sub1); // 输出: Hello

        // 截取从索引5开始，到索引10结束
        String sub2 = str.substring(5, 10);
        System.out.println("   substring(5, 10) 结果: " + sub2); // 输出: World
        System.out.println("======================================");

        // 2. substring(int beginIndex) - 从传入索引截取到末尾
        // 从索引5开始一直截取到最后
        String sub3 = str.substring(5);
        System.out.println("2. substring(5) 结果: " + sub3); // 输出: World
        System.out.println("======================================");

        // 3. replace(CharSequence target, CharSequence replacement) - 替换字符串
        String sentence = "Java is fun, Java is powerful";
        // 将所有的 "Java" 替换为 "Python"
        String replacedStr = sentence.replace("Java", "Python");
        System.out.println("3. 原字符串: " + sentence);
        System.out.println("   replace(\"Java\", \"Python\") 结果: " + replacedStr);
        // 输出: Python is fun, Python is powerful
        System.out.println("======================================");

        // 4. contains(CharSequence s) - 判断是否包含某个字符串
        boolean hasWorld = str.contains("World");
        boolean hasJava = str.contains("Java");
        System.out.println("4. str.contains(\"World\") 结果: " + hasWorld); // 输出: true
        System.out.println("   str.contains(\"Java\") 结果: " + hasJava);   // 输出: false
        System.out.println("======================================");

        // 5. startsWith(String prefix) - 判断是否以某个字符串开头
        boolean startWithHello = str.startsWith("Hello");
        boolean startWithWorld = str.startsWith("World");
        System.out.println("5. str.startsWith(\"Hello\") 结果: " + startWithHello); // 输出: true
        System.out.println("   str.startsWith(\"World\") 结果: " + startWithWorld); // 输出: false
        System.out.println("======================================");

        // 6. split(String regex) - 按照某个规则分割字符串，返回字符串数组
        String fruits = "apple,banana,orange,grape";
        // 按照逗号分割
        String[] fruitArray = fruits.split(",");
        System.out.println("6. 原字符串: " + fruits);
        System.out.print("   split(\",\") 结果数组内容为: ");
        for (String fruit : fruitArray) {
            System.out.print("[" + fruit + "] ");
        }
        // 输出: [apple] [banana] [orange] [grape]
        System.out.println();
    }

    private static void demo2() {
        // 1. 创建字符串对象
        String s = "abc";
        String s1 = "abc";
        String s2 = new String("abc");
        String s3 = "Abc";
        //求字符串的长度
        System.out.println(s.length());
        //获取第二个字符
        System.out.println(s.charAt(1));
        //比较两个字符串是否相同
        System.out.println(s.equals(s1));// 这个比较的是内容
        System.out.println(s.equals(s2));// 这个比较的是内容
        System.out.println(s == s1);// 这个比较的是地址
        System.out.println(s == s2);
        //比较两个字符串是否相同（忽略大小写）
        System.out.println(s.equals(s3));
        System.out.println(s.equalsIgnoreCase(s3));
        //切割，按照切割点切割，按照逗号切割
        System.out.println("======================================");
        /*
            注意事项：
                0、切割完后，切割点不保留。
                1、切割点最好不要在前后否则和你想的不太一样
                2、切割点不能使用 . , 这个方法是正则表达式 , . 在正则中代表匹配所有字符。如果非要使用.来切割，需要使用\\.
         */
        String s4 = "aaa.bbb.ccc.ddd";
        String[] s4Array = s4.split("\\.");
        System.out.println(s4Array.length);
        for (int i = 0; i < s4Array.length; i++) {
            System.out.println(s4Array[i]);
        }
    }

    private static void demo1() {
        // 构造
        String s1 = new String(); // 相当于 ""，其实也没啥用
        String s2 = new String("abc");// 相当于 "abc"，没啥用
        byte[] arr = {97, 98, 99};
        String s3 = new String(arr);// 相当于 "abc"，功能性构造，可以将字节数组转换成字符串
        char[] value = {'a', 'b', 'c'};
        String s4 = new String(value);// 相当于 "abc"，功能性构造，可以将字符数组转换成字符串

        // 常量方式（推荐）
        String s5 = "abc";

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
//        s1 = "hello";
//        System.out.println(s1);
    }
}
