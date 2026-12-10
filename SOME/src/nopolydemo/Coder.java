package nopolydemo;

// 无多态版本：Coder 和 Manager 毫无关系，getId、getName 只能再抄一遍
public class Coder {
    private String id;
    private String name;
    private double baseSalary;
    private int projectCount;
    private double pricePerProject;

    public Coder(String id, String name, double baseSalary, int projectCount, double pricePerProject) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        this.projectCount = projectCount;
        this.pricePerProject = pricePerProject;
    }

    public double calcSalary() {
        return baseSalary + projectCount * pricePerProject;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
