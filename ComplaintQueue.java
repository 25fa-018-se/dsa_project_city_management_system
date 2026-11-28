public class ComplaintQueue {
    private class Node {
        Complaint data;
        Node next;

        Node(Complaint data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;

    // Add a new report at the rear of the queue.
    public void enqueue(Complaint complaint) {
        Node newNode = new Node(complaint);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Remove the oldest report (FIFO).
    public Complaint dequeue() {
        if (front == null) {
            return null;
        }

        Complaint removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return removed;
    }

    // Remove a particular report when it is assigned through the heap.
    public void removeById(int id) {
        Node current = front;
        Node previous = null;

        while (current != null) {
            if (current.data.getId() == id) {
                if (previous == null) {
                    front = current.next;
                } else {
                    previous.next = current.next;
                }

                if (current == rear) {
                    rear = previous;
                }
                return;
            }

            previous = current;
            current = current.next;
        }
    }

    public boolean isEmpty() {
        return front == null;
    }
}
