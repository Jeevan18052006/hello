package oops.basics.pillars.Abstraction;

public interface Payment {
    void pay();

    default void refund(){
        System.out.println("Refund");
    }
}
class UPI implements Payment {
    public void pay() {
        System.out.println("paying through UPI");
    }
}
class CreditCard implements Payment{
    public void pay() {
        System.out.println("paying through CreditCard");
    }
}
class Cash implements Payment{
    public void pay() {
        System.out.println("paying through Cash");
    }
}
class Drivercode{
    public static void main(String[] args) {
        Payment p = new UPI();
        p.pay();
    }
}
