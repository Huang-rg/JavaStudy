package cn.itlz.finaldemo.demo2;

public class Test {
    public static void main(String[] args) {
        method(Week.MONDAY); // Call the method
    }
    public static void method(Week week) {
        if (week == Week.MONDAY) {
            System.out.println("It's Monday!");
        } else if (week == Week.TUESDAY) {
            System.out.println("It's Tuesday!");
        } else if (week == Week.WEDNESDAY) {
            System.out.println("It's Wednesday!");
        } else if (week == Week.THURSDAY) {
            System.out.println("It's Thursday!");
        } else if (week == Week.FRIDAY) {
            System.out.println("It's Friday!");
        } else if (week == Week.SATURDAY) {
            System.out.println("It's Saturday!");
        } else if (week == Week.SUNDAY) {
            System.out.println("It's Sunday!");
        }
    }

}
