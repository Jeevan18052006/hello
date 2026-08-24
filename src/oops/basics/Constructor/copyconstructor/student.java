package oops.basics.Constructor.copyconstructor;

public class student {
    String name;
    int rollNo;

    student(String name, int rollNo){
        this.name = name;
        this.rollNo = rollNo;
    }

// copy constructor

    student(student s1){
        this.name = s1.name;
        this.rollNo = s1.rollNo;
    }

    public static void main(String[] args) {
        student s1 = new student("Messi",1);
        student s2 = new student(s1);

        System.out.println(s1 == s2);
        s2.rollNo = 10;
        System.out.println(s2.rollNo);
    }
}
