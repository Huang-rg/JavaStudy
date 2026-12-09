package cn.itlz.base;
/*目标：字面量
    理解并能够输出字面量，描述生活中的数据
          生活           程序
    整数：10，            10
    浮点数（小数）：10.5，        10.5
    字符：我，          '我'
    布尔值：真/假，        true/false
    字符串：hello，    "hello"
    空值：啥都没，          null
* */
public class constants {
    public static void main(String[] args) {
//        打印整数
        System.out.println(10);
//        打印字符串
        System.out.println("hello");
//        打印布尔值
        System.out.println(true);
//        打印字符
        System.out.println('我'); // Err: Too many characters in character literal
    }
}
