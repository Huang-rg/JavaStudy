package cn.ithrg.testjdbc;
/*
    测试：
        白盒测试：
            所有的代码以及测试逻辑可以清晰看到源码，比较难，需要测试人员会写逻辑！！！
        灰盒测试：
            一部分是封装的，一部分是写代码的
        黑盒测试：
            第三方将测试案例编写好，并且封装好，不让外界看到内部的源码，测试人员只需要输入参数查看结果即可。
 */

import cn.ithrg.A;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.*;

@SpringBootTest // 集成的 ioc 容器中的 bean（如果你不需要对容器中的 bean 进行测试， SpringBootTest 加不加都行。）
public class JDBCTest {

    @Autowired
    private A a;


    //测试用例，测试方法
    /*
        （1）测试方法名推荐：test要测试的方法
        （2）测试方法不能有参数、不能有返回值类型
    * */
    @Test
    public void test() throws ClassNotFoundException, SQLException {

        // 1、注册驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 2、获取链接
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/db001", "root", "123456");
        // 3、获取执行者
        Statement statement = connection.createStatement();
        // 4、执行sql
        ResultSet res = statement.executeQuery("select * from db001.StudentDao");
        // 5、解析结果
        while (res.next()) {
            System.out.println(res.getString("id"));
            System.out.println(res.getString("name"));
            System.out.println(res.getInt("age"));
        }
        // 6、释放资源
        res.close();
        statement.close();
        connection.close();
    }

    @Test
    public void test1() throws ClassNotFoundException, SQLException {

        // 1、注册驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 2、获取链接
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/db001", "root", "123456");
        // 3、获取执行者
        Statement statement = connection.createStatement();
        // 4、执行sql
        ResultSet res = statement.executeQuery("select * from db001.StudentDao");
        // 5、解析结果
        while (res.next()) {
            System.out.println(res.getString("id"));
            System.out.println(res.getString("name"));
            System.out.println(res.getInt("age"));
        }
        // 6、释放资源
        res.close();
        statement.close();
        connection.close();
    }
}
