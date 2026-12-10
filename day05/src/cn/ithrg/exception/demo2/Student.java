package cn.ithrg.exception.demo2;

public class Student {
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 200) {
                throw new AgeOutOfBoundsException("年龄不合法o，你是人吗？");
        } else {
            this.age = age;
        }

    }
}
