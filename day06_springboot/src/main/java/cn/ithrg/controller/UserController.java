package cn.ithrg.controller;

import cn.ithrg.pojo.User;
import cn.ithrg.service.UserService;
import cn.ithrg.service.impl.UserServiceImpl;
import cn.ithrg.service.impl.UserServiceImpl1;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/*
    IOC: 控制反转，将对象的创建权交给 spring 容器管理，让 spring 容器帮我们创建对象存入到 ioc 容器中
        @Component：标注当前类的对象需要被放到 ioc 容器中
            @Controller：专门用于标注控制层的bean（Bean 就是“被 Spring 托管的对象”。）
            @Service：专门用于标注业务层的bean
            @Repository：专门用于标注dao层的bean
            他们三个都和 @Component 没啥区别
    DI：依赖注入，
        @Autowired：从 ioc 容器中根据类型获取对象
            如果一个类型的 bean 在 ioc 容器中存在多个，那咋办？
                （1） 不要手贱将同一个类型的 bean 在 ioc 容器中创建多个
                （2） 使用 @Qualifier("beanName")根据名字注入
                （3） 标注 bean 的优先级，@Primary（带@Primary的优先级最高）
                （4） 使用 @Resource(name = "beanName") 根据名字注入
    关于我自己的一点理解：
        @Component 一般是 service 层使用的，@Autowired 一般是 controller 层使用的，
        我们为了保证未来切换服务的时候，只去修改 service 层，而不去修改 controller 层。
 */
// 标注是一个应用接口类
@RestController
public class UserController {
    //    @Autowired // 从 ioc 容器中根据类型获取对象
//    @Qualifier("userServiceImpl")
    @Resource(name = "userServiceImpl") // 根据名字注入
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
