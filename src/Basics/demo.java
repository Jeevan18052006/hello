package Basics;

public class  demo {
    public static void main(String[] args) {
        System.out.println("Hello");
    }

    public static class sum {
        public static void main(String[] args) {
            int num =5, sum=0;
            for(int i=0;i<=num;i++){
                sum=sum+i;
            }
            System.out.println("Basics.demo.sum="+sum);
        }
    }
}
