package cn.itlz.oop.demo;

public class FGOServant {
//属性
    String name; //姓名
    int level; //等级
    String NoblePhantasm;//宝具(大招)
    int ATK;//满级攻击力(90级)
    int HP;//满级血量(90级)
    String Position; //职阶

//行为
    public void attack() {
        System.out.println("攻击");
    }
    public void NoblePhantasm() {
        System.out.println("使用宝具");
    }
}
