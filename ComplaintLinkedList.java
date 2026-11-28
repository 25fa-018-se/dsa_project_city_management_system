public class ComplaintLinkedList {
    private class Node {
        Complaint data;
        Node next;

        Node(Complaint data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void add(Complaint complaint) {
        Node newNode = new Node(complaint);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    public Complaint[] toArray() {
        Complaint[] result = new Complaint[size];
        Node current = head;
        int index = 0;

        while (current != null) {
            result[index] = current.data;
            index++;
            current = current.next;
        }

        return result;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("No complaints have been submitted yet.");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.println("--------------------------------");
            System.out.println(current.data);
            current = current.next;
        }
    }

    public int getSize() {
        return size;
    }
}
