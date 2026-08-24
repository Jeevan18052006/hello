package oops.basics.pillars.polymorphism.complie_time;

public class Addition {
    int add(int a, int b){
        return a+b;
    }
    int  add(int a, int b, int c){
        return a+b+c;
    }
}

class Drivecode{
    public static void main(String[] args) {
        Addition obj =new Addition ();
        System.out.println(obj.add(1,2));
        System.out.println(obj.add(1,2,3));
    }
}
