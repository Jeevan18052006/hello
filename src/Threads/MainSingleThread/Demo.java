package Threads.MainSingleThread;

public class Demo {
    static void main() {
        System.out.println("main Thread Started!");
        for(int i=0;i<=5;i++) {
            System.out.println("Main Thread " + i);
        }
        System.out.println("main Thread Stopped!");
    }
}
