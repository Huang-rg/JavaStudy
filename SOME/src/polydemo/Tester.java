package polydemo;

// 这个类是"后来新增"的岗位，用来验证：加新类型时，Test 里的 totalSalary 一行都不用改
public class Tester extends Employee {
    // 发现的 bug 数量
    private int bugCount;

    public Tester() {
    }

    public Tester(String id, String name, double baseSalary, int bugCount) {
        super(id, name, baseSalary);
        this.bugCount = bugCount;
    }

    // 测试工资 = 基础工资 + 每个 bug 50 元
    @Override
    public double calcSalary() {
        return baseSalary + bugCount * 50;
    }

    public int getBugCount() {
        return bugCount;
    }

    public void setBugCount(int bugCount) {
        this.bugCount = bugCount;
    }
}
