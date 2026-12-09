package cn.itlz.interfacedemo.demo3;
/*
    接口的使用场景及作用？？？
        作用：定义规则和规范的
        啥时用？
            案例：
                猫、羊、狗、青蛙 四个动物，使用你学过的技术完成这些类的描述
                细节要求：
                    都有 品种和颜色（属性）
                    都要 吃饭（方法）
                    狗和青蛙，都有游泳功能
                分析：
                    1、定义一个动物类：共同的属性跟行为：属性（breed，color）、方法（eat → 规则和规范）
        作用：接口可以弥补单继承的不足，可以让我们继承父类的同时，也可以实现多个接口，接口可以支持多实现
        接口和抽象类的区别？？？
            抽象类：限制所有的子类都要遵循规则规范
            接口：可以让类选择性的遵循规则规范
 */
public class Test {
    public static void main(String[] args) {
        // 使用dog
        Dog dog = new Dog("哈士奇", "白色");
        dog.eat();
        dog.swim();

        // 使用sheep
        Sheep sheep = new Sheep("羊", "白色");
        sheep.eat();
//        // 使用frog
//        Frog frog = new Frog("青蛙", "绿色");
//        frog.eat();
//        frog.swim();
/*        Animal cat = new Cat("加菲猫", "橘色");
        Animal dog = new Dog("哈士奇", "白色");
        Animal frog = new Frog("青蛙", "绿色");
        cat.eat();
        dog.eat();
        frog.eat();
        dog.swim();
        frog.swim();*/
    }
}
