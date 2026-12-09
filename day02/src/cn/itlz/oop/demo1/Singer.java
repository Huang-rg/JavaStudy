package cn.itlz.oop.demo1;

public class Singer {
    //    String singerName;//这样也可以的
    String name;

    public void sing(String name) {
        System.out.println("歌手：" + this.name + "\n正在深情演唱：" + name);
    }

}
