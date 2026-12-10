package polydemo;

public class Coder extends Employee {
    // 参与项目数、每个项目的提成
    private int projectCount;
    private double pricePerProject;

    public Coder() {
    }

    public Coder(String id, String name, double baseSalary, int projectCount, double pricePerProject) {
        super(id, name, baseSalary);
        this.projectCount = projectCount;
        this.pricePerProject = pricePerProject;
    }

    // 程序员工资 = 基础工资 + 项目数 * 单个提成
    @Override
    public double calcSalary() {
        return baseSalary + projectCount * pricePerProject;
    }

    public int getProjectCount() {
        return projectCount;
    }

    public void setProjectCount(int projectCount) {
        this.projectCount = projectCount;
    }

    public double getPricePerProject() {
        return pricePerProject;
    }

    public void setPricePerProject(double pricePerProject) {
        this.pricePerProject = pricePerProject;
    }
}
