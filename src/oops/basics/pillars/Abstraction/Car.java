package oops.basics.pillars.Abstraction;

abstract class Car {
   abstract void start();
    void brake(){
        System.out.println("Car stops");
    }
}

class BMW extends Car {
    void start(){
        System.out.println("BMW starts with a button");
    }
}

class Toyota extends Car {
    void start(){
        System.out.println("Toyota starts with a key");
    }
}

class Drivercosde{
    public static void main(String[] args) {
    }
}
