package DataStructure.LinkedList.DLL;

public class DLL {
    class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    Node head;

    public DLL() {
        head = null;
    }

    void insertAtHead(int val) {
        Node n = new Node(val);
        if (head == null) {
            head = n;
            return;
        }
        n.next = head;
        head.prev = n;
        head = n;
    }
}
