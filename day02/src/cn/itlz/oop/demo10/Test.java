package cn.itlz.oop.demo10;
/*
    经理:
        属性:姓名(name), 工资(salary), 工号(workId), 奖金(bonus)
        方法:工作(work)
            名字为xxx的经理, 工资为xxx, 工号为xxx, 奖金为xxx, 正在工作
    程序员
        属性:姓名(name), 工资(salary), 工号(workId)
        方法:工作(work)
            名字为xxx的程序员, 工资为xxx, 工号为xxx, 正在工作

 */
public class Test {
    public static void main(String[] args) {
        Manager manager = new Manager();
        //感受一下无参
        manager.setName("甲");
        manager.setSalary(6000);
        manager.setWorkId("003");
        manager.setBonus(800);
        manager.work();

        Manager manager1 = new Manager("黄瑞刚", 5000, "001", 1000);
        manager1.work();

        System.out.println("=====================");
        Programmer programmer = new Programmer("张三", 3000, "002");
        programmer.work();

    }

}
