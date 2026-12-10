package cn.ithrg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//标注这是一个启动类
@SpringBootApplication
public class App {
    public static void main(String[] args) {
        //启动项目
        SpringApplication.run(App.class, args);
    }
}
