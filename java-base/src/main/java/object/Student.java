package object;

public class Student {
    int number; // 学号
    int state; // 年级
    int score; //成绩

    public Student() {
        // this 在无参构造器里调用有参构造器
        this(12, 2, 88);
    }

    public Student(int number, int state, int score) {
        this.number = number;
        this.state = state;
        this.score = score;
    }

    public void info() {
        System.out.println("number: " + number + " state: " + state + " score: " + score);

    }

}
