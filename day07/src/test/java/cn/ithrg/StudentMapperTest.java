package cn.ithrg;

import cn.ithrg.mapper.StudentMapper;
import cn.ithrg.pojo.Student;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/*
    测试类：
        类名：要测试的类Test
        @SpringBootTest 这个注解标注需要加入 IOC 容器，可以对容器内部的 bean 进行测试
 */
@SpringBootTest
public class StudentMapperTest {
    // 注入容器中的 bean
    @Autowired
    private StudentMapper studentMapper;

    /*
        测试方法：
            方法名：testXxxx
            大部分没有参数和返回值
     */
    @Test
    public void testDeleteWrapper() {
        LambdaQueryWrapper<Student> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Student::getAge, 20);

        int delete = studentMapper.delete(lqw);
        System.out.println("删除结果：" + delete);
    }

    @Test
    public void testAdd() {
        Student student = new Student(null, "小黄人", 98);

        int result = studentMapper.insert(student);
        System.out.println("添加结果：" + result);
    }

    @Test
    public void testSelect() {
        List<Student> students = studentMapper.selectList(null);
        students.forEach(System.out::println);
    }
}
