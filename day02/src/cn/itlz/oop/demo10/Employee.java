package cn.itlz.oop.demo10;

public class Employee {
    //属性
    private String name;
    private double salary;
    private String workId;

    //行为
    public void work() {
    }

    //构造参数
    //无参构造
    public Employee() {
    }
    //有参构造
    public Employee(String name, double salary, String workId) {
        this.name = name;
        this.salary = salary;
        this.workId = workId;
    }

    //set和get方法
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

    public String getWorkId() {
        return workId;
    }

    public void setWorkId(String workId) {
        this.workId = workId;
    }
}
