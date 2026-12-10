package cn.ithrg.service.impl;

import cn.ithrg.dao.UserDao;
import cn.ithrg.pojo.User;
import cn.ithrg.service.UserService;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component // 标注这个需要被Spring创建对象，并且将对象存入到ioc容器中，可以将后期被别人获取
public class UserServiceImpl1 implements UserService {
    private UserDao userDao = new UserDao();

    public List<User> findAll() {
        // 1、
        System.out.println("第二种业务的方案");
        System.out.println("1、接收controller层的数据");
        System.out.println("2、对数据进行业务处理。。。。。");
        System.out.println("3、调用dao层更新数据，或者查询数据");
        List<User> all = userDao.findAll();
        System.out.println("4、返回结果给controller层");
        return all;


    }
}
