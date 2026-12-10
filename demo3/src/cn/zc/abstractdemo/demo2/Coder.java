package cn.zc.abstractdemo.demo2;

public class Coder extends Employee {
    // 构造
    public Coder() {
    }
    public Coder(int id, String name, double salary) {
        super(id, name, salary);
    }

    //行为
    @Override
    public void work() {
        System.out.println("工号是：" + getId() + "姓名是：" + getName() + "工资为：" + getSalary() + "的程序员正在写代码");
    }
}
