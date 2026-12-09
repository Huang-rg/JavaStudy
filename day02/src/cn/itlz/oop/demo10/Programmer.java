package cn.itlz.oop.demo10;

public class Programmer extends Employee {
    //属性满足了那么我们重写方法

    //方法
    @Override
    public void work() {
//        super.work();
        System.out.println("名字为" + getName() + "的程序员, 工资为" + getSalary() + "(元)" + ", 工号为" + getWorkId() + ", 正在工作");
    }

    //写构造
    //无参
    public Programmer() {
    }

    //有参
    public Programmer(String name, double salary, String workId) {
        super(name, salary, workId);
    }
}
