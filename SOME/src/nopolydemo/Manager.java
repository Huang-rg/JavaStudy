package nopolydemo;

// 无多态版本：Manager 不继承任何人，自己管好自己
public class Manager {
    private String id;
    private String name;
    private double baseSalary;
    private double bonus;

    public Manager(String id, String name, double baseSalary, double bonus) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    public double calcSalary() {
        return baseSalary + bonus;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
