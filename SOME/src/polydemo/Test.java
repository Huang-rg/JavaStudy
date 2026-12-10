package polydemo;

public class Test {
    public static void main(String[] args) {
        // 父类型数组，装各种子类对象：这就是"父装子"
        Employee[] staff = {
                new Manager("001", "张三", 5000, 3000),
                new Coder("002", "李四", 6000, 3, 800),
                new Tester("003", "王五", 4500, 20)
        };

        double total = totalSalary(staff);
        System.out.println("------------------------------");
        System.out.println("公司本月工资总支出：" + total);
    }

    // 关键看这个方法：
    // 1. 参数类型是抽象父类 Employee，不认识任何具体子类
    // 2. 没有 if-else 判断类型，只有一个 e.calcSalary()
    // 3. 后来新增 Tester 时，这个方法一个字都没改过
    public static double totalSalary(Employee[] staff) {
        double sum = 0;
        for (Employee e : staff) {
            // 编译看左边：Employee 有 calcSalary 才能写这句
            // 运行看右边：执行 Manager / Coder / Tester 谁的版本，看真实对象是谁
            double salary = e.calcSalary();
            System.out.println(e.getId() + " " + e.getName()
                    + "（" + e.getClass().getSimpleName() + "）本月工资：" + salary);
            sum += salary;
        }
        return sum;
    }
}
