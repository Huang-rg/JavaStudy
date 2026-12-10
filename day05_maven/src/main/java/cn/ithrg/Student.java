package cn.ithrg;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // 帮我们生成 getter 和 setter 、toString 、equals 和 hashCode 方法
@NoArgsConstructor // 无参构造方法
@AllArgsConstructor // 有参构造方法

public class Student {
    // 属性
    private String name;
    private int age;

    // 行为
    public void study() {
        System.out.println(name + "正在好好学习");
    }
}
