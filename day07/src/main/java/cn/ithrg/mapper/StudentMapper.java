package cn.ithrg.mapper; // 建议放到 cn.ithrg.dao 下

import cn.ithrg.pojo.Student;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {
    // select * from student

    // 自己手写 SQL 语句
    @Select("select * from hm_student")
    List<Student> findAll();
}