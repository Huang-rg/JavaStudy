package cn.ithrg;

import cn.ithrg.mapper.StudentMapper;
import cn.ithrg.pojo.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class StudentMapperTest {
    @Autowired
    private StudentMapper studentMapper;

    @Test
    public void testSelect() {
        List<Student> students = studentMapper.selectList(null);
        students.forEach(System.out::println);
    }
}
