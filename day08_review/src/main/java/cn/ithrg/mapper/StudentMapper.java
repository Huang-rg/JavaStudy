package cn.ithrg.mapper; // 建议放到 cn.ithrg.dao 下

import cn.ithrg.pojo.Student;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
/*
    如何使用 xml 方式配置自定义 sql
    1、需要在 resources 目录下创建一个和 Mapper 类同名的 xml 文件以及同级目录（最好创建同级目录）
        或者将 xml 文件放到 resources/mapper 目录下，必须是高版本的 MyBatis 才支持，低版本的需要在配置文件中配置 xml 的位置
        如果低版本必须在配置文件中配置 mapper 所在的路径：  mapper-location: classpath*:hrg/*.xml
        Directory：/ -> 代表目录分隔符：cn/ithrg/dao/StudentMapper.xml
    2、xml 中设置文档声明以及约束，自动生成，需要在根标签<mapper>中的 namespace 中设置映射 Mapper 接口的全类名
        全类名：包名 + "." + 类名（cn.ithrg.mapper.StudentMapper）
    3、通过指定的标签配置指定的 sql ，指定标签有<select><insert><update><delete>，其中 id 属性要和方法名保持一致
    4、查询的话需要设置 resultType 属性，设置为实体的全类名。
*/

@Mapper
public interface StudentMapper extends BaseMapper<Student> {
    // select * from Student
    // 自己手写 SQL 语句
//    @Select("select * from hm_student")————当你选择使用 XML 方式配置 SQL 语句时，这里就不用了
    List<Student> findAll();

    // xml 的单表查询
    public List<Student> findByCondition(String name, Integer age);

    public int deleteByAge(Integer...ages); // Integer...ids 是可变参，本质上是一个数组，可以储存多个相同类型数据的容器，

}