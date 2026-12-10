package cn.ithrg.service.impl;

import cn.ithrg.dao.UserDao;
import cn.ithrg.pojo.User;
import cn.ithrg.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

//@Component // 标注这个需要被 Spring 创建对象，并且将对象存入到 ioc 容器中，可以将后期被别人获取
@Service
@Primary
public class UserServiceImpl implements UserService {
    @Autowired // 从ioc容器中根据类型获取对象
    private UserDao userDao;

    public List<User> findAll() {
        // 1、
        System.out.println("第一种业务的方案");
        System.out.println("1、接收controller层的数据");
        System.out.println("2、对数据进行业务处理。。。。。");
        System.out.println("3、调用dao层更新数据，或者查询数据");
        List<User> all = userDao.findAll();
        System.out.println("4、返回结果给controller层");
        return all;
    }

    @Override
    public List<User> delete() {
        return List.of();
    }
}
