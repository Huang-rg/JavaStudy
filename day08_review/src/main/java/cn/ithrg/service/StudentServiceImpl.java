package cn.ithrg.service;

import cn.ithrg.mapper.StudentMapper;
import cn.ithrg.pojo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public List<Student> findAll() {
        List<Student> students = studentMapper.findAll();

        return students;
    }

}
