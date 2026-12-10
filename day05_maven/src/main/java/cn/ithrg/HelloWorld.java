package cn.ithrg;

import cn.hutool.core.io.FileUtil;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        FileUtil.copy("d:\\Desktop\\梯子的费用图.png", "d:\\Desktop\\梯子的费用图1111111.png", true);
        System.out.println("复制完成！");
    }
}
