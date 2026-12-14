package toObject;

public class Person {
    int age;
    String name;
    int sex;

    public static void main(String[] args) {
        Person p1 = new Person();
        p1.study();
        p1.showAge();
        int age = p1.setAge(12);
        p1.showAge();
    }

    void study() {
        System.out.println("studying");
    }

    void showAge() {
        System.out.println(age);
    }

    int setAge(int i) {
        this.age = i;
        return age;
    }
}
