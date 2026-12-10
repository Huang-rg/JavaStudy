package cn.zc.abstractdemo.demo2;

public abstract class Employee {
    // 属性：工号、姓名、工资
    private int id;
    private String name;
    private double salary;

    //构造方法
    // 无参构造方法
    public Employee() {
    }

    // 全参构造方法
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // set、get
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // 行为：工作，方法体没有办法书写，我们可以将该方法定义成抽象方法
    public abstract void work();

}
