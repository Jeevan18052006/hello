package oops.basics.pillars.Abstraction;

public interface Wifi {
    void connect();
}

class Laptop implements Wifi {
    public void connect() {
        System.out.println("Laptop connected to Wifi");
    }
}

class Phone  implements Wifi {
    public void connect() {
        System.out.println("Phone connected to Wifi");
    }
}