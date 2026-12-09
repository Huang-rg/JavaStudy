package cn.itlz.strngbuilder;
/*
    目标：StringBuilder类的使用
    构造：
        StringBuilder(); // ""
        StringBuilder(String str); // 创建可变字符串默认值是给定的内容
    功能：StringBuilder是可变字符串，擅长的是字符串拼接！！！
        StringBuilder append(任意类型的数据);  // 拼接内容并将自己返回
        StringBuilder reverse();  // 反转字符串内容
        StringBuilder toString();  // 将StringBuilder转换String类型
 */
public class Test {
    public static void main(String[] args) {
        // 1、通过构造创建一个StringBuilder对象
        StringBuilder sb = new StringBuilder();
//        sb.append("黄瑞刚");
        sb.append("黄瑞刚").append("真坏").append("真帅").append("真可爱");
        System.out.println(sb);
        System.out.println(sb.reverse());
    }
}
