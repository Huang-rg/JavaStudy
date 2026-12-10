package nopolydemo;

// 无多态版本：Tester 也是独立的，公共代码第三次抄写
public class Tester {
    private String id;
    private String name;
    private double baseSalary;
    private int bugCount;

    public Tester(String id, String name, double baseSalary, int bugCount) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        this.bugCount = bugCount;
    }

    public double calcSalary() {
        return baseSalary + bugCount * 50;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
