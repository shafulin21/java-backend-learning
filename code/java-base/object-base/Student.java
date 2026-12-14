package toObject;

import jdk.jfr.Timestamp;

public class Student {
    int number; // 学号
    int state; // 年级
    int score; //成绩

    public void info() {
        System.out.println("number: " + number + " state: " + state + " score: " + score);

    }

}
