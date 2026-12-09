package array;

/*
    目标：掌握数组的定义格式
    概念：存储多个相同类型的数据的容器
    格式：
        静态初始化方式：
            简化格式：数据类型[] 数组名 = {元素1, 元素2, 元素3, ...}
            完整格式：数据类型[] 数组名 = new 数据类型[]{元素1, 元素2, 元素3, ...}
        动态初始化方式：已知长度不知元素
            数据类型[] 数组名 = new 数据类型[长度]
    数组的访问：
        数组申请的是一个连续的空间，我们数组其实记录的是数组的首地址，数组为每个元素设置了编号，
        从0开始，专业称呼叫索引（角标、下标）到数组长度减1
        格式：
            数组名[索引]
    遍历：访问数组的每一个元素的动作叫做遍历
        数组的属性：length可以多态获取数组的长度
    数组的注意事项：
        1、数组一旦创建，长度不能改变
        2、不能访问数组不存在的索引，否则会出现ArrayIndexOutOfBoundsException
        3、所有的引用数据类型都可以使用null作为默认值，但是null是不能直接使用，否则会出现空指针异常

 */
public class Test {
    public static void main(String[] args) {

    }

    private static void demo6() {
        int[] arr = {123, 45, 324, 34, 532, 434};
        // 定义求和变量
        int sum = 0;
        // 2. “遍历数组”拿到每一个数字，将其累加到sum中
        for (int i = 0; i < arr.length; i++) {
            // 取出元素 ===> 数组名[索引]
            sum += arr[i];
        }
        System.out.println(sum);
    }

    private static void demo5() {
    /*        //1、数组一旦创建，长度不能改变
            int[] arr = new int[5];
    //        arr = new int[6];
            arr[5] = 100;
            System.out.println(arr[5]);*/
        //3、所有的引用数据类型都可以使用null作为默认值，但是null是不能直接使用，否则会出现空指针异常
//        int[] arr = null;
//        System.out.println(arr[0]);//NullPointerException
        String[] arr = new String[5]; // {null, null, null, null, null}
        int[] arr1 = new int[5]; // {0, 0, 0, 0, 0}
    }

    private static void demo4() {
        int[] arr = new int[]{12, 3, 5, 6, 7, 8, 9, 10, 11, 12, 13, 666, 888, 999};
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

//        快捷输入(数组名.fori)：arr.fori。可以快速生成
        for (int i = 0; i < arr.length; i++) {

        }
    }

    private static void demo3() {
        int[] arr = new int[]{12, 3, 5, 6, 7};
        System.out.println(arr[4]);
        arr[4] = 100;
        System.out.println(arr[4]);
    }

    private static void demo2() {
        // 采用动态初始化方式创建数组
        int[] arr = new int[10];
    }

    private static void demo1() {
        // 创建数组 ===> 静态初始化
        int[] a = {1, 2, 3, 4, 5};
        double[] arr2 = {1.1, 2.2, 3.3, 4.4, 5.5};
        String[] arr3 = {"Hello", "World", "Java"};

        int[] a1 = new int[]{1, 2, 3, 4, 5};
        Student[] arr4 = {
                new Student("张三", 18),
                new Student("李四", 19),
                new Student("王五", 20),
                new Student("赵六", 21),
                new Student("张三", 18)
        };

//      完整格式和简化格式有啥区别？？？     完整格式支持先定义后赋值，但是简化格式必须一气呵成
//        int[] a2;
//        a2 = {1, 2, 3, 4, 5};
        int[] a2;
        a2 = new int[]{1, 2, 3, 4, 5};

        method(new int[]{1, 2});
    }

    public static void method(int[] arr) {

    }
}
