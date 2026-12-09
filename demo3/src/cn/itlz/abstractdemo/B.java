package cn.itlz.abstractdemo;
// 快捷键：遇到报错按下alt + enter 可以快速修复报错
public class B extends A {
    @Override
    public void cry() {
        System.out.println("我是重写A的抽象方法");
    }
}
