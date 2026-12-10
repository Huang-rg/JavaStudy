package map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/*
    目标：掌握Map集合的遍历方式
    第一种：Set<K> keySet();
        1、通过Map集合获取所有的键的set集合，
        2、可以通过Set集合遍历得到所有的键，
        3、然后通过map.get(键)，得到对应的值。
    第二种：Set<Entry<K,v>> entrySet();
        1、通过Map集合entrySet()得到键值对对象的set集合，
        2、遍历键值对对象的set集合，得到一个键值对对象
        3、通过键值对对象 K getKey(); V getValue();
    第三种：forEach遍历
 */
public class Test1 {
    public static void main(String[] args) {
        demo3();

    }

    private static void demo3() {
        Map<String, Integer> map = new HashMap<>();
        map.put("张三", 18);
        map.put("李四", 19);
        map.put("王五", 20);

        map.forEach((key, value) -> System.out.println(key + ":" + value));
    }

    private static void demo2() {
        Map<String, Integer> map = new HashMap<>();
        map.put("张三", 18);
        map.put("李四", 19);
        map.put("王五", 20);
        //1、通过Map集合entrySet()得到键值对对象的set集合，
        Set<Map.Entry<String, Integer>> entries = map.entrySet();

        //2、遍历所有的键值对对象,得到每一个键值对对象
        for (Map.Entry<String, Integer> entry : entries) {
            //3、通过键值对对象 K getKey(); V getValue();
            String key = entry.getKey();
            Integer value = entry.getValue();
            System.out.println(key + ":" + value);
        }
    }

    private static void demo1() {
        Map<String, Integer> map = new HashMap<>();
        map.put("张三", 18);
        map.put("李四", 19);
        map.put("王五", 20);
        //第一种遍历方式
        //1、通过Map的keySet()方法获取所有的键的set集合
        Set<String> keys = map.keySet();
        System.out.println(keys);
        //2、遍历所有的键
        for (String key : keys) {
            //3、通过map.get(键)方法获取对应的值
            int value = map.get(key);
            System.out.println(key + ":" + value);
        }
    }
}
