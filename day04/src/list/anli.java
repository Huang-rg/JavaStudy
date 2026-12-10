package list;

import java.util.ArrayList;
import java.util.Iterator;

/*
现在假如购物车中存储了如下这些商品：Java入门，宁夏枸杞，黑枸杞，人字拖，特级枸杞，枸杞子
现在用户不想买枸杞了，选择了批量删除，请完成该需求
 */
public class anli {
    public static void main(String[] args) {
        demo2();
    }

    private static void demo2() {
        //1、使用Iterator迭代器
        ArrayList<String> list = new ArrayList<>();
        list.add("Java入门");
        list.add("宁夏枸杞");
        list.add("黑枸杞");
        list.add("人字拖");
        list.add("特级枸杞");
        list.add("枸杞子");
        //2、用迭代器进行遍历
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            String s = iterator.next();
            if (s.contains("枸杞")) {
                iterator.remove();
            }
        }
        System.out.println(list);
    }

    private static void demo1() {
        ArrayList<String> as = new ArrayList<>();
        as.add("Java入门");
        as.add("宁夏枸杞");
        as.add("黑枸杞");
        as.add("人字拖");
        as.add("特级枸杞");
        as.add("枸杞子");

        for (int i = 0; i < as.size(); i++) {
            // 判断当前元素是否包含"枸杞"的字眼
            if (as.get(i).contains("枸杞")) {
                as.remove(i);
                i--;
            }
        }
        System.out.println(as);
    }
}
