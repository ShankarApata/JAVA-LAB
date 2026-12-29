
class Student {
    int id;
    String name;

    Student(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Shankar");
        Student s2 = new Student(102, "Rahul");
        Student s3 = new Student(103, "Arjun");

        System.out.println("Student Details:");

        s1.display();
        s2.display();
        s3.display();
    }
}
