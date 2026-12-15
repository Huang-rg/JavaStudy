/*
package cn.ithrg.dao;

import cn.ithrg.pojo.Student;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
*/
/*
我写的笔记：
    1、注意：接口和接口之间的关系叫继承
    2、取代了之前的 Repository ；现在 Mapper 内部用的是动态代理技术帮你造的接口的实现类
*//*


@Mapper // mybatis 会创建该接口的实现类对象，并且将实现类对象加入到 ioc 容器中，实现开箱即用
public interface StudentDao extends BaseMapper<Student> {
    // 查询：select * from student

    // 删除：delete from student where 条件

}
*/
