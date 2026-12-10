package polydemo;

public abstract class Employee {
    // 工号用 String，这样 "001" 的前导零不会丢
    private String id;
    private String name;
    // 基础工资：子类计算时要用，所以用 protected
    protected double baseSalary;

    public Employee() {
    }

    public Employee(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // 每个岗位的工资算法都不一样，父类无法给出通用实现
    // 定义成抽象方法，强制所有子类重写
    public abstract double calcSalary();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
}
