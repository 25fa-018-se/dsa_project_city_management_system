public class ComplaintHashTable {
    private static final int SIZE = 101;

    private class HashNode {
        int key;
        Complaint value;
        HashNode next;

        HashNode(int key, Complaint value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private HashNode[] buckets;

    public ComplaintHashTable() {
        buckets = new HashNode[SIZE];
    }

    private int hash(int key) {
        return Math.abs(key) % SIZE;
    }

    // Separate chaining handles two IDs that map to the same bucket.
    public void insert(Complaint complaint) {
        int index = hash(complaint.getId());
        HashNode newNode = new HashNode(complaint.getId(), complaint);

        if (buckets[index] == null) {
            buckets[index] = newNode;
        } else {
            HashNode current = buckets[index];

            while (current.next != null) {
                if (current.key == complaint.getId()) {
                    current.value = complaint;
                    return;
                }
                current = current.next;
            }

            if (current.key == complaint.getId()) {
                current.value = complaint;
            } else {
                current.next = newNode;
            }
        }
    }

    public Complaint search(int id) {
        int index = hash(id);
        HashNode current = buckets[index];

        while (current != null) {
            if (current.key == id) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }
}
