package ExceptionHandling;

public class E3 {
    static void main(String[] args) {
        int age=20;
        if (age>=18){
            System.out.println("Eligible - Access");
        }else {
            throw new RuntimeException("Not Eligible ");
        }
    }
}
