package cn.itlz.abstractdemo.demo3;
/*
    共性的属性和行为
        属性：名字，余额
        行为：支付
 */
public abstract class Card {
    // 属性
    private String name;
    private double balance;

    // 行为：每一类的卡片的支付逻辑不一致，在父类中不需要写逻辑，限制子类写自己的逻辑
    public abstract void pay(double money);

    public Card(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public Card() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
