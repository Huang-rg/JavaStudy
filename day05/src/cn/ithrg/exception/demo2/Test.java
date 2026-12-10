package cn.ithrg.exception.demo2;
import java.io.File;

/*
    目标：
        学会使用异常描述自己的问题 ===> 自己学会定义异常类型，自定义异常
    步骤：
        1、定义一个异常类继承 RuntimeException（常识性问题） 或者 Exception （专业性问题）
        2、重写无参和带String原因的有参构造即可。
        3、通过 throw 将创建的异常扔给调用者


 */
public class Test {
    public static void main(String[] args) {
//        Student student = new Student();
//        student.setAge(12);
//        student.setName("小米");
//
//        System.out.println(student.getAge());

//        System.out.println(System.getProperty("java.home"));


    }

/*    public class CheckJdk {
        public static void main(String[] args) {
            for (File root : File.listRoots()) {
                scan(root);
            }
        }

        private static void scan(File dir) {
            File[] files = dir.listFiles();
            if (files == null) return;
            for (File f : files) {
                if (f.isDirectory()) {
                    scan(f);
                } else if ("javac.exe".equalsIgnoreCase(f.getName())) {
                    System.out.println(f.getParentFile().getParent());
                }
            }
        }
    }*/

}
