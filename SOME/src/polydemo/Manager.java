package polydemo;

public class Manager extends Employee {
    // 管理奖金
    private double bonus;

    public Manager() {
    }

    public Manager(String id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    // 管理者工资 = 基础工资 + 奖金
    @Override
    public double calcSalary() {
        return baseSalary + bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}
