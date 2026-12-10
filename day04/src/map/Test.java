package map;

import java.util.HashMap;

/*
    目标：掌握HashMap的创建以及常见gn功能
    概念：键值对集合，一次存一对元素，其中键不能重复，值可以重复
    构造：
        HashMap<K,V>();
    功能：CRUD
        添加&修饰：put()
            boolean put(K key, V value);将键值对存入到map集合，如果键重复，则将新值覆盖旧值，返回旧值
        查询：get()
            V get(Object key);根据键获取对应的值，如果键不存在，则返回 null
        删除：remove()
            V remove(Object key);根据键删除对应的键值对，并返回对应的值，如果键不存在，则返回 null
        修改：put()
            V put(K key, V value);修改成功返回原值，修改失败返回 null
        获取长度：size()
            int size();获取map集合中键值对的个数
        判断：isEmpty(), containsKey(), containsValue()
            boolean isEmpty();判断map集合是否为空
            boolean containsKey(Object key);判断map集合中是否包含指定的键
            boolean containsValue(Object value);判断map集合中是否包含指定的值
//        遍历：keySet(), values(), entrySet()
 */
public class Test {
    public static void main(String[] args) {
        //1、创建HashMap集合存储省份和省会城市的数据
        HashMap<String, String> capital = new HashMap<String, String>();
//        //2、添加 河南省 郑州
//        String result = capital.put("河南", "绿城");
//        System.out.println(result);
//        String result1 = capital.put("河南", "郑州");
//        System.out.println(result1);
//        System.out.println(capital);


        capital.put("河北", "石家庄");
        capital.put("山西", "太原");
        capital.put("内蒙古", "呼和浩特");

        //获取河北省会
        String capitalOfHebei = capital.get("河北");
        System.out.println(capitalOfHebei);
        System.out.println("======================");
        //删除河北省
        String removedValue = capital.remove("河北");
        System.out.println(removedValue);
        System.out.println(capital);
        System.out.println("======================");
        //获取集合长度
        int size = capital.size();
        System.out.println(size);
        System.out.println("======================");
        //判断是否包含湖南省
        boolean containsHunan = capital.containsKey("湖南");
        System.out.println(containsHunan);
        //是否包含太原
        boolean containsTaiyuan = capital.containsValue("太原");
        System.out.println(containsTaiyuan);



        System.out.println(capital);



        capital.put("辽宁", "沈阳");
        capital.put("吉林", "长春");
        capital.put("黑龙江", "哈尔滨");
        capital.put("上海", "上海");
        capital.put("江苏", "南京");
        capital.put("浙江", "杭州");
        capital.put("安徽", "合肥");
        capital.put("福建", "福州");
        capital.put("江西", "南昌");
        capital.put("山东", "济南");
        capital.put("河南", "郑州");
        capital.put("湖北", "武汉");
        capital.put("湖南", "长沙");
        capital.put("广东", "广州");
        capital.put("海南", "海口");
        capital.put("四川", "成都");
        capital.put("贵州", "贵阳");
        capital.put("云南", "昆明");
        capital.put("陕西", "西安");
        capital.put("甘肃", "兰州");
        capital.put("青海", "西宁");
        capital.put("台湾", "台北");
        capital.put("北京", "北京");
        capital.put("天津", "天津");
        capital.put("香港", "香港");
        capital.put("澳门", "澳门");
    }
}
