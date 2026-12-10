package cn.ithrg.service;

import cn.ithrg.pojo.User;

import java.util.List;

public interface UserService {
    List<User> findAll();

    List<User> delete();
}
