package cn.ithrg.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
    标注：他是一个应用接口类
    应用接口类：跟 interface 无关，我们称对接前端的方法都叫做应用接口
    如何去编写应用接口类呢？
        步骤：
            1、定义一个类，建议类名以 Controller 结尾
            2、需要在类上加一个注解@RestController，标注这个类是应用接口类
            3、在类中编写应用接口
            4、给应用接口设置访问路径@RequestMapping（“访问路径”）

    我们建议将我们应用接口的功能拆分成三层架构，将我们的功能分离解耦合，可以提高某些功能的复用性和维护性。
    Controller: 控制层
        1、接收前端数据
        2、封装数据
        3、将数据递归给业务层处理并且得到业务层的结果
        4、将结果相应给前端
    Service: 业务层
        1、接收 controller 层给的数据
        2、业务操作（① 数据检验 ② 补全数据 ③ 表和表数据关联 ④ 多表相关的业务联动......）
        3、调用 dao 层将数据持久化、调用 dao 层查询数据
        4、将得到的数据交给 controller 层
    DAO: 数据访问层
        1、接收 service 层给的数据
        2、操作数据库
        3、将结果返回给 service 层
 */
@RestController
public class HelloController {
    //如何标志路径呢？👇
    @RequestMapping("/hello")
    public String Method(String name) {
        System.out.println("hello Spring Boot");
        return "Hello" + name;
    }

    @RequestMapping("/hello2")
    public String method2() {
        // 1、接受前端给的数据
        // 第一种、第二种、第三种、第四种

        // 2、封装数据
        // 自动手动、框架封装
        // 3、检验数据
        // 校验数据完整性，数据健壮性，数据的安全性，数据和数据的关联性。
        // 4、持久化更新数据 ---> 利用数据库将数据持久化到磁盘中

        return "Hello Spring Boot";
    }


}
