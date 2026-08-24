package oops.basics.pillars.Abstraction;

abstract class RBI {
    abstract int ROI();

    void welcomeMessage(){
        System.out.println("welcome");
    }
    static void termsAndConditions(){
        System.out.println("Some terms and conditions");
    }
}


class HDFC extends RBI {
    int ROI(){
        return 6;
    }
}

class SBI extends RBI {
    int ROI(){
        return 10;
    }

}

class Drivecode {
    public static void main(String[] args) {
        HDFC hdfc = new HDFC();
        System.out.println(hdfc.ROI());
        hdfc.welcomeMessage();

        SBI sbi = new SBI();
        System.out.println(sbi.ROI());
    }
}
