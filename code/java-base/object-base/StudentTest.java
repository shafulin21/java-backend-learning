package toObject;

import toObject.Student;


public class StudentTest {

    public static void main(String[] args) {
        Student[] students = new Student[20];
        for (int i = 0; i < students.length; i++) {
            students[i] = new Student();
            students[i].number = i + 1;
            students[i].state = (int) (Math.random() * 6 + 1); //[1,6]
            students[i].score = (int) (Math.random() * 101);//[1,100]
        }

        for (int i = 0; i < students.length; i++) {
            if (students[i].state == 3) {
                students[i].info();
            }
        }
    }

}
