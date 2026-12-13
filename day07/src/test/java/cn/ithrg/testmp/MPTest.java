package cn.ithrg.testmp;

import cn.ithrg.dao.StudentDao;
import cn.ithrg.pojo.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest // 集成 ioc 容器
public class MPTest {

    // 注入 dao 层的接口的实现类对象
    @Autowired
    private StudentDao studentDao;

    // 编写测试方法
    @Test

    public void test() {
        List<Student> list = studentDao.selectList(null);
        for (Student student : list) {
            System.out.println(student);
        }
    }
}
