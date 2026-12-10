package nopolydemo;

public class NoPolyTest {
    public static void main(String[] args) {
        // 没有共同父类，只能装进 Object 数组，类型信息全丢了
        Object[] staff = {
                new Manager("001", "张三", 5000, 3000),
                new Coder("002", "李四", 6000, 3, 800),
                new Tester("003", "王五", 4500, 20)
        };

        printReport(staff);
        System.out.println("------------------------------");
        System.out.println("公司本月工资总支出：" + totalSalary(staff));
    }

    // 功能一：算总工资 —— 必须为每种类型写一个分支
    public static double totalSalary(Object[] staff) {
        double sum = 0;
        for (Object o : staff) {
            if (o instanceof Manager) {
                sum += ((Manager) o).calcSalary();
            } else if (o instanceof Coder) {
                sum += ((Coder) o).calcSalary();
            } else if (o instanceof Tester) {
                sum += ((Tester) o).calcSalary();
            }
        }
        return sum;
    }

    // 功能二：打印工资表 —— 同一套 if-else 再抄一遍
    public static void printReport(Object[] staff) {
        for (Object o : staff) {
            if (o instanceof Manager) {
                Manager m = (Manager) o;
                System.out.println(m.getId() + " " + m.getName() + "（Manager）本月工资：" + m.calcSalary());
            } else if (o instanceof Coder) {
                Coder c = (Coder) o;
                System.out.println(c.getId() + " " + c.getName() + "（Coder）本月工资：" + c.calcSalary());
            } else if (o instanceof Tester) {
                Tester t = (Tester) o;
                System.out.println(t.getId() + " " + t.getName() + "（Tester）本月工资：" + t.calcSalary());
            }
        }
    }
}
