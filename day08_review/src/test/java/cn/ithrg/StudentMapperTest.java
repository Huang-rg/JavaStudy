package cn.ithrg;

import cn.ithrg.mapper.StudentMapper;
import cn.ithrg.pojo.Student;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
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

    /*
        测试：根据动态条件查询
        1、纯 mp 方式 ===> 适合单表动态查询
        2、xml 的方式 ===> 适合单表、多表动态查询
    * */

    @Test
    public void testSelectByCondition() {
        String name = "";
        Integer age = 18; // 前端接收的 age 一定是 Integer 类型
        LambdaQueryWrapper<Student> lqw = new LambdaQueryWrapper<>();
        lqw.like(name != null && name.length() > 0, Student::getName, name).eq(age != null, Student::getAge, age);

        List<Student> students = studentMapper.selectList(lqw);
/*        for (Student student : students) {
            System.out.println(student);
        }*/
        students.forEach(System.out::println);
    }

    @Test
    public void testSelectByCondition1() {
        List<Student> students = studentMapper.findByCondition(null, 19);
        students.forEach(System.out::println);
    }

    @Test
    public void testDeleteByAge() {
        int i = studentMapper.deleteByAge(19, 20);
        System.out.println(i);
    }

    @Test
    public void testAdd() {
        Student student = new Student(null, "小黄人", 98);

        int result = studentMapper.insert(student);
        System.out.println("添加结果：" + result);
    }

}
