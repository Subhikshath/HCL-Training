
public class Student {

    String name;
    int age;
    String department;

    public Student(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    public void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }
}
