package oops.basics.pillars.inhertance.superkeyword;

public class Person {
    String Fname;
    String Lname;

    Person(String Fname, String Lname){
        this.Fname = Fname;
        this.Lname = Lname;
    }
}

class Student extends Person{
    int rollNo;

    Student(String Fname, String Lname, int rollNo){
        super(Fname, Lname);
        this.rollNo = rollNo;
    }
    void printDeails() {
        System.out.println("Frist Name:"+Fname);
        System.out.println("Last Name:"+Lname);
        System.out.println("Roll No:"+rollNo);
    }
}
class DriveCode{
    public static void main(String[] args) {
        Student s1 = new Student("Jeevan", "S", 51);
        s1.printDeails();
    }
}