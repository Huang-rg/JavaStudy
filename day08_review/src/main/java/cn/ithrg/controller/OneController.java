package cn.ithrg.controller;

import cn.ithrg.mapper.StudentMapper;
import cn.ithrg.pojo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/one")
public class OneController {
    // 1、给应用接口设置访问路径@RequestMapping（“访问路径”）
    // localhost:8080/one?name=xxx
    @Autowired // 那我原称为自动找对象
    private StudentMapper studentMapper;

    @GetMapping
    public List<Student> findAll() {
//        return studentMapper.selectList(null); // 或 studentMapper.findAll()
        return studentMapper.findAll();
    }
}
