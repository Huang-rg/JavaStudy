package dataProcessing;

import java.nio.file.Files;
import java.nio.file.Path;

public class DiffDemo {
    public static void main(String[] args) throws Exception {
        Path file1 = Path.of("D:\\Desktop\\chat_history.json");
        Path file2 = Path.of("D:\\Desktop\\Untitled-2.json");

        // 返回 -1L 表示两份文件一字不差；否则返回第一个不相同字节的位置
        long mismatchIndex = Files.mismatch(file1, file2);

        if (mismatchIndex == -1L) {
            System.out.println("两份文档完全一致");
        } else {
            System.out.println("不一致，差异从第 " + mismatchIndex + " 个字节开始");
        }
    }
}