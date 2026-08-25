package Threads.Lambda.RunnableInterface;

class MyTask1 implements Runnable {
    public void run(){
        System.out.println("Task1 is Running");
    }
}

class MyTask2 implements Runnable {
    public void run(){
        System.out.println("Task2 is Running");
    }
}

class Demo{
    public static void main(String[] args) {
        Thread t1= new Thread(new Runnable(){
            @Override
            public void run(){
                System.out.println("Task1 is Running");
            }
        });
    }
}