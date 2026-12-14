public class Student {
    String name;
    int marks;
    int rollNo;
    String section;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    Student(String name, int rollNo, int marks) {
        // this.name = name;
        this.rollNo = rollNo;
        // this.marks = marks;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aman", 43);
        Student s2 = new Student("Raaz", 44, 21);
        System.out.println(s1.name);
        System.out.println(s2.rollNo);
    }
}
