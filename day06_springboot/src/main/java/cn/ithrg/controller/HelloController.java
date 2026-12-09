package cn.ithrg.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
    标注：他是一个应用接口类
    应用接口类：跟interface无关，我们称对接前端的方法都叫做应用接口
    如何去编写应用接口类呢？
        步骤：
            1、定义一个类，建议类名以Controller结尾
            2、需要在类上加一个注解@RestController，标注这个类是应用接口类
            3、在类中编写应用接口
            4、给应用接口设置访问路径@RequestMapping（“访问路径”）
 */
@RestController
public class HelloController {
//如何标志路径呢？👇
    @RequestMapping("/hello")
    public String Method(String name) {
        System.out.println("hello Spring Boot");
        return "Hello" + name;
    }
}
