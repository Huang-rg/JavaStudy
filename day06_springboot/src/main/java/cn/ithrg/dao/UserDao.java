package cn.ithrg.dao;

import cn.ithrg.pojo.User;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

//@Component // 标注这个需要被 Spring 创建对象，并且将对象存入到 ioc 容器中，可以将后期被别人获取
@Repository
public class UserDao {
    public List<User> findAll() {
        System.out.println("1、接收 service 层的数据");
        System.out.println("2、将数据使用数据库的技术持久化更新数据或查询数据");
        System.out.println("3、将结果返回给 service 层");
        List<User> users = List.of(new User("张三", "zhangsan", 18, "12345678901"), new User("李四", "lisi", 19, "12345678902"), new User("王五", "wangwu", 20, "12345678903"));
        return users;
    }
}
