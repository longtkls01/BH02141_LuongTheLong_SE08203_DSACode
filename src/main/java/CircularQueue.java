public class CircularQueue {
    private int[] data;
    private int head;
    private int tail;
    private int count;

    CircularQueue(int capacity) {
        data = new int[capacity];
        head = 0;
        tail = 0;
        count = 0;
    }

    boolean isEmpty() {
        return count == 0;
    }

    boolean isFull() {
        return count == data.length;
    }

    int size() {
        return count;
    }

    void enqueue(int x) {
        if (isFull()) {
            throw new IllegalStateException("Queue overflow");
        }

        data[tail] = x;
        tail = (tail + 1) % data.length;
        count++;
    }

    int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow");
        }

        int x = data[head];

        head = (head + 1) % data.length;
        count--;
        return x;
    }

    int front() {
        if(isEmpty()){
            throw new IllegalStateException("Queue underflow");
        }
        return data[head];
    }
}
