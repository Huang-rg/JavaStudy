package cn.ithrg.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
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
    private Integer id;
    private String name;
    private Integer age;
}
