package cn.ithrg.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableName;

@Data
@AllArgsConstructor
@NoArgsConstructor
//@TableName("hm_student") // 这个只有当实体类和表名不一致的时候可以设置我们的映射的表名——这个优先级比全局设置高点
public class Student {
/*    public Student(Integer id, String username, Integer age) {
        this.id = id;
        this.username = username;
        this.age = age;
    }*/
    /*
    // 注意：未来写实体类跟数据库对接的时候，千万要记得，所有的数据都用包装类型，不要用基本数据类型，因为数据库可以存储 null：
    类别	基本数据类型（不能存 null）	对应的包装类型（可以存 null）
    整数	byte	Byte
    整数	short	Short
    整数	int	Integer
    整数	long	Long
    小数	float	Float
    小数	double	Double
    字符	char	Character
    布尔	boolean	Boolean
    */

    /*
        IdType.AUTO: 自增（默认走数据库自己的策略，如果手动给了那就用手动给的）
        IdType.INPUT: 手动输入,如果没有手动输入，则使用数据库自己的主键管理机制
        IdType.ASSIGN_UUID: 自动生成 UUID
        IdType.NONE: 不使用主键
        IdType.ASSIGN_ID: 自动生成 ID（默认使用雪花算法）
    */
//    @TableId(type = IdType.AUTO)
//    @TableId(type = IdType.ASSIGN_ID)
//    @TableId(type = IdType.ASSIGN_UUID)
    private Integer id;

    //    @TableField("name")
    private String name;
    private Integer age;

//    @TableField(exist = false)
//    private String email;

    // select id, username, age, email from hm_student
}