package cn.itlz.oop.demo10;

public class Manager extends Employee {

    //必须手动写无参    //无参构造
    public Manager() {
    }

    //有参构造
    public Manager(String name, double salary, String workId, double bonus) {
        super(name, salary, workId);
        this.bonus = bonus;
    }

    //定义额外的属性:奖金
    private double bonus;

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    //方法重写
    @Override
    public void work() {
//        super.work();
        System.out.println("名字为" + getName() + "的经理, 工资为" + getSalary() + "(元)" + ", 工号为" + getWorkId() + ", 奖金为" + this.bonus + ", 正在工作");
    }

}
