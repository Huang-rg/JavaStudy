package cn.ithrg.testmp;

import cn.ithrg.dao.StudentDao;
import cn.ithrg.pojo.Student;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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

    @Test // int insert(T entity) ：向数据表插入一条记录
    public void testInsert() {
        Student stu = new Student(6, "hrg", 22);
        int row = studentDao.insert(stu);
        System.out.println(row);
        System.out.println("插入成功");
    }

    @Test // T selectById(Serializable id)：根据主键查询一条记录，并封装到一个指定的实体类对象中
    public void testSelectById() {
        Student stu = studentDao.selectById(6);
        System.out.println(stu);

    }

    @Test // List<T> selectByIds(Collection idList)：根据id集合查询多条记录，并封装到一个指定的实体类对象集合中
    public void testSelectByIds() {
        List<Student> students = studentDao.selectByIds(List.of(1, 2, 3, 4, 5, 6));
        students.forEach(System.out::println);
    }

    @Test // int updateById(T entity)：根据id更新一条记录
    public void testUpdateById() {
        Student stu = new Student(6, "黄瑞刚", 18);
        int row = studentDao.updateById(stu);
        System.out.println(row);
    }

    @Test // int deleteById(Serializable id)：根据id删除一条记录
    public void testDeleteById() {
        studentDao.deleteById(6);
        System.out.println("删除成功");
    }

    @Test // int deleteByIds(Collection idList)：根据id集合删除记录
    public void testDeleteByIds() {
        studentDao.deleteByIds(List.of(1, 2, 3, 4));
        System.out.println("删除成功");
    }

    @Test // int insert(T entity) ：向数据表插入一条记录
    public void testInsert1() {
        studentDao.insert(new Student(7, "hrg", 18));
        System.out.println("插入成功");
    }

    @Test
    public void testWrapper1() {
        // QueryWrapper<Student> queryWrapper = new QueryWrapper<>();
        // UpdateWrapper<Student> updateWrapper = new UpdateWrapper<>();
        QueryWrapper<Student> queryWrapper = new QueryWrapper<>();
        queryWrapper.ge("age", 18);
        /*
            基础条件：
                <（lt）, >（gt）, <=（le）, >=（ge）, =, !=(<>)（ne）
            简化条件：
                between 小值 and 大值 ===> 简化区间判断
                id in (值1，值2，...) ===> id = 值1 or id = 值2 or ...
            对null（空）判断
                is null 或者 is not null
            模糊查询：
                like：like如果不结合通配符就是 = 号
                %：匹配任意字符
                _：匹配任意单个字符
        * */
        List<Student> students = studentDao.selectList(queryWrapper);
        students.forEach(System.out::println);

    }

    @Test
    public void testWrapper2() {
        // QueryWrapper<Student> queryWrapper = new QueryWrapper<>();
        // UpdateWrapper<Student> updateWrapper = new UpdateWrapper<>();
        QueryWrapper<Student> queryWrapper = new QueryWrapper<>();

        //like         "%张%" ---> 包含张的
        //likeLeft      "%张" ---> 以张为结尾的
        //likeRight      "张%" ---> 以张为开头的
//        queryWrapper.like("name", "张");
//        queryWrapper.likeLeft("name", "张");
        queryWrapper.likeRight("name", "张");
        /*
            基础条件：
                <（lt）, >（gt）, <=（le）, >=（ge）, =, !=(<>)（ne）
            简化条件：
                between 小值 and 大值 ===> 简化区间判断
                id in (值1，值2，...) ===> id = 值1 or id = 值2 or ...
            对null（空）判断
                is null 或者 is not null
            模糊查询：
                like：like如果不结合通配符就是 = 号
                %：匹配任意字符
                _：匹配任意单个字符
        * */
        //        queryWrapper.ge("age", 18);
//        queryWrapper.between("age", 17, 19);19
//        queryWrapper.ge("age", 18).le("age", 19);
//        queryWrapper.in("age", 16, 20);
//        queryWrapper.isNull("name");
        List<Student> students = studentDao.selectList(queryWrapper);
        students.forEach(System.out::println);
    }

    /*
    UpdateWrapper 比 QueryWrapper 更强大，UpdateWrapper 完全能取代 QueryWrapper，因为 UpdateWrapper 继承了 QueryWrapper

    UpdateWrapper：不仅可以写条件，而且还能设置 sql 修改我们的数据
    * */

/*    @Test
    public void testWrapper6() {
        UpdateWrapper<Student> updateWrapper = new UpdateWrapper<>();
        QueryWrapper<Student> queryWrapper = new QueryWrapper<>();
        // 将满足条件的姓名修改为张十八
        updateWrapper.setSql("name={0}", "张十八").eq("id",1);

        studentDao.update(null, updateWrapper);
    }*/

    @Test
    public void testWrapper6() {
        Student student = studentDao.selectById(1);
        student.setName("张大嘴");

        studentDao.updateById(student);
    }

    @Test
    public void testWrapper7() {
        // LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        // LambdaUpdateWrapper<Student> updateWrapper = new LambdaUpdateWrapper<>();
        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.ge(Student::getAge, 18); // 要回填一个叫SFunction的东西——这是个函数式接口——那么就用匿名内部类给他造子类即可。
/*
    基础条件：
        <（lt）, >（gt）, <=（le）, >=（ge）, =, !=(<>)（ne）
    简化条件：
        between 小值 and 大值 ===> 简化区间判断
        id in (值1，值2，...) ===> id = 值1 or id = 值2 or ...
    对null（空）判断
        is null 或者 is not null
    模糊查询：
        like：like如果不结合通配符就是 = 号
        %：匹配任意字符
         _：匹配任意单个字符
*/
        List<Student> students = studentDao.selectList(queryWrapper);
        students.forEach(System.out::println);


    }

    @Test
    public void testWrapper8() {
        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(Student::getAge, 18, 33); // 要回填一个叫SFunction的东西——这是个函数式接口——那么就用匿名内部类给他造子类即可。
/*
    基础条件：
        <（lt）, >（gt）, <=（le）, >=（ge）, =, !=(<>)（ne）
    简化条件：
        between 小值 and 大值 ===> 简化区间判断
        id in (值1，值2，...) ===> id = 值1 or id = 值2 or ...
    对null（空）判断
        is null 或者 is not null
    模糊查询：
        like：like如果不结合通配符就是 = 号
        %：匹配任意字符
         _：匹配任意单个字符
*/
        List<Student> students = studentDao.selectList(queryWrapper);
        students.forEach(System.out::println);
    }

    // 标记：2026-12-14 15:47:59————答疑1：LambdaQueryWrapper 的问题
    @Test
    public void testWrapper9() {
        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(Student::getAge, Student::getName);
        queryWrapper.orderByAsc(Student::getAge);// Desc 是降序，Asc 是升序
        List<Student> list = studentDao.selectList(queryWrapper);
        for (Student student : list) {
            System.out.println(student);
        }
    }

    /*
    测试分页
    快捷键：ctrl + alt + 左右：在原窗口和查看类的窗口切换。
    */
    @Test
    public void testPage() {
        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.ge(Student::getAge, 18);
        Page<Student> page = new Page<>(1, 5);
        // 快捷键：Ctrl + Alt + B 显示接口的实现类
//        Page<Student> list = studentDao.selectPage(page, null);

        studentDao.selectPage(page, queryWrapper);

        List<Student> records = page.getRecords();
        for (Student record : records) {
            System.out.println(record);
        }

    }


}