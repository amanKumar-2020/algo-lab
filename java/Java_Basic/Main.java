 class Person {
    String name;
    
    Person(String name){
        this.name = name;
    }
}

class Student extends Person {
    int rollNo;
    String section;

    Student(String name, int rollNo, String section) {
        super(name);
        this.rollNo = rollNo;
        this.section = section;
    }

    public void printDetails() {
        System.out.print("Student Details: ");
        System.out.println(this.name + ", " + this.rollNo + ", " + section);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("aman", 21, "F");

        s1.printDetails();
    }
}