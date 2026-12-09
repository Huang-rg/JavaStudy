package cn.itlz.base;

/*
        总结：java的代码一般写到类中，类中可以定义很多方法，但是主方法是程序的入口，是被jvm自动识别的，是固定写法
        public static void main(String[] args){
            // 编写代码
        }
        快捷键：
            1、psvm 快速生成java的入口函数的方法，这个原来是主方法，是Java规定的入口方法，写法必须这么写！！！
            2、sout：打印语句
            3、ctrl + d：快速复制当前行数据
            4、ctrl + alt + L：格式化代码
            5、ctrl + /：快速生成单行注释
            6、ctrl + shift + /：快速生成多行注释
* */
public class HelloWorld {
    // psvm 快速生成java的入口函数的方法，这个原来是主方法，是Java规定的入口方法，写法必须这么写！！！
    public static void main(String[] args) {// sout 打印语句
        System.out.println("黄瑞刚好帅啊啊啊啊啊！！！！！！啊啊啊啊啊啊");
//        打印helloworld
        System.out.println("helloworld");
        
    }
}
