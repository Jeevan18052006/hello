package oops.basics.withAttributes;

public class Car {
    String Brand;
    int ManuDate;


    Car(String Brand, int ManuDate) {
        this.Brand = Brand;
        this.ManuDate = ManuDate;
    }

    void printdeails(){
        System.out.println("Brand:"+Brand);
        System.out.println("ManuDate:"+ManuDate);
    }

    public static void main(String[] args) {
        Car c1 = new Car("BMW",2000);
        Car c2 = new Car("audi",2001);

        System.out.println("Brand="+c1.ManuDate);
        c1.printdeails();
    }

}
