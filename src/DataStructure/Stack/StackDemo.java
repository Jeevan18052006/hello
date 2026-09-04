package DataStructure.Stack;

public class StackDemo {
    int[] arr;
    int top;
    int size;

    StackDemo(int size) {
        this.size = size;
        top = -1;
        arr = new int[size];
    }

    void push(int val) {
        if (top == size - 1) {
            System.out.println("Overflow");
            return;

        }
        arr[++top] = val;
    }

    void pop() {
        if (top == -1) {
            System.out.println("Underflow");
            return;
        }
        System.out.println("Popped: " + arr[top]);
        arr[top] = 0; // optional clear
        top--;
    }

    boolean isEmpty() {
        return top == -1;
    }
}

class Driver {
    public static void main(String[] args) {
        StackDemo st = new StackDemo(5); // use custom stack
        st.push(11);
        st.push(22);
        st.pop(); // pops 22
        st.pop(); // pops 11
        st.pop(); // shows "Underflow"
    }
}
