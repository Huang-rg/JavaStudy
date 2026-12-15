package cn.ithrg.controller;

import cn.ithrg.mapper.StudentMapper;
import cn.ithrg.pojo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentMapper studentMapper;

    /*    @GetMapping
        public List<Student> findAll() {
            return studentDao.selectList(null);
        }*/
    @GetMapping
    public List<Student> findAll() {
        return studentMapper.findAll(); // 调手写的
    }
}
