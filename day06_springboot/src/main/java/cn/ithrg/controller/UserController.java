package cn.ithrg.controller;

import cn.ithrg.pojo.User;
import cn.ithrg.service.UserService;
import cn.ithrg.service.impl.UserServiceImpl;
import cn.ithrg.service.impl.UserServiceImpl1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// 标注是一个应用接口类
@RestController
public class UserController {
    @Autowired // 从ioc容器中根据类型获取对象
    private UserService userService;// 希望从容器中拿对象，必须将对象放入到容器中才行


    // 查询所有用户
    @RequestMapping("/findAll") // 标注这是一个请求处理方法，处理请求的路径为/findAll
    public List<User> findAll() {
        System.out.println("1、接收前端的数据");
        System.out.println("2、如果数据复杂需要封装数据");
        System.out.println("3、调用service层的功能将封装好的递交给业务层去处理，得到业务层的结果~~~");

        List<User> all = userService.findAll();
        System.out.println("4、将结果返回给前端");
        return all;
    }
}
