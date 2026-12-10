package cn.zc.abstractdemo.demo2;

public class Manager extends Employee {
    // 构造方法
    public Manager() {
    }

    public Manager(int id, String name, double salary, double bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }

    // 额外的属性
    private double bonus;

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public void work() {
        System.out.println("工号为" + getId() + "名字为" + getName() + "薪资为" + getSalary() + "奖金为" + bonus + "的管理者正在工作");
    }
}
