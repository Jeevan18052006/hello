package DataStructure.Queue;

public class Queue {
    int[] arr;
    int front;
    int back;
    int size;

    Queue(int size) {
        this.size = size;
        arr = new int[size];

        front = -1;
        back = -1;
    }

    void push(int val) {

        if (back == size - 1) {
            System.out.println("Overflow!");
            return;
        }

        back++;
        arr[back] = val;

        if (front == -1) {
            front++;
        }
    }

    void pop() {

        if (front == -1 || front > back) {
            System.out.println("Underflow!");
            return;
        }

        System.out.println("Deleted: " + arr[front]);

        arr[front] = 0;
        front++;

        if (front > back) {
            front = -1;
            back = -1;
        }
    }
    int peek() {

        if (front == -1 || front > back) {
            System.out.println("Queue is empty!");
            return -1;
        }

        return arr[front];
    }

    boolean isEmpty() {
        return front == -1;
    }

    void display() {

        if (front == -1 || front > back) {
            System.out.println("Queue is empty!");
            return;
        }

        for (int i = front; i <= back; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }
}


class Driver {

    public static void main(String[] args) {

        Queue q = new Queue(5);

        q.push(10);
        q.push(30);
        q.push(40);
        q.push(50);

        System.out.println("Queue:");
        q.display();

        System.out.println("Front: " + q.peek());

        q.pop();
        q.pop();

        System.out.println("After Pop:");
        q.display();

        System.out.println("Front: " + q.peek());

        System.out.println("Is Empty: " + q.isEmpty());
    }
}
