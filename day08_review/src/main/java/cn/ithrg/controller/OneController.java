package cn.ithrg.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OneController {
    // 1、给应用接口设置访问路径@RequestMapping（“访问路径”）
    // localhost:8080/one?name=xxx
    @RequestMapping("/one")
    public String MethodOne(String name) {
        System.out.println("Hello Spring Boot");
        return "Hello" + name;
    }
}
