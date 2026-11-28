public class PriorityMaxHeap {
    private Complaint[] heap;
    private int size;

    public PriorityMaxHeap() {
        heap = new Complaint[10];
        size = 0;
    }

    public void insert(Complaint complaint) {
        if (size == heap.length) {
            resize();
        }

        heap[size] = complaint;
        int current = size;
        size++;

        // Move the new item up while its priority is higher.
        while (current > 0) {
            int parent = (current - 1) / 2;

            if (heap[current].getPriority() <= heap[parent].getPriority()) {
                break;
            }

            swap(current, parent);
            current = parent;
        }
    }

    // Removes and returns the complaint with the highest priority.
    public Complaint extractMax() {
        if (size == 0) {
            return null;
        }

        Complaint highest = heap[0];
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;

        int current = 0;

        // Move the new root down to restore the max-heap property.
        while (true) {
            int left = 2 * current + 1;
            int right = 2 * current + 2;
            int largest = current;

            if (left < size &&
                heap[left].getPriority() > heap[largest].getPriority()) {
                largest = left;
            }

            if (right < size &&
                heap[right].getPriority() > heap[largest].getPriority()) {
                largest = right;
            }

            if (largest == current) {
                break;
            }

            swap(current, largest);
            current = largest;
        }

        return highest;
    }

    private void swap(int first, int second) {
        Complaint temporary = heap[first];
        heap[first] = heap[second];
        heap[second] = temporary;
    }

    private void resize() {
        Complaint[] bigger = new Complaint[heap.length * 2];

        for (int i = 0; i < heap.length; i++) {
            bigger[i] = heap[i];
        }

        heap = bigger;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
