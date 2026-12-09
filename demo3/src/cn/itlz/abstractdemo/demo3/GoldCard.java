package cn.itlz.abstractdemo.demo3;

public class GoldCard extends Card {
    public GoldCard(String name, double balance) {
        super(name, balance);
    }

    public GoldCard() {
    }

    // 行为
    @Override
    public void pay(double price) {
        // 1、先打折
        double actual = price * 0.8;
        // 2、再判断余额够不够
        if (getBalance() < actual){
            System.out.println("余额不足,支付失败");
            return;
        }
        // 扣钱
        setBalance(getBalance() - actual);
        System.out.println("支付成功,您的本次账单原价是：" + price + "，由于您是尊贵的金卡爸爸，享受8折优惠，优惠后金额为：" + actual + "，您目前的余额为：" + getBalance());
    }
}
