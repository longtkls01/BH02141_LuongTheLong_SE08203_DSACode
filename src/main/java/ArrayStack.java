public class ArrayStack {
    private int[] data;
    private int top;

    ArrayStack(int capacity) {
        data = new int[capacity];
        top = -1;
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == data.length - 1;
    }

    int size() {
        return top + 1;
    }

    void push(int x) {
        if (isFull()) {
            throw new IllegalStateException("Stack overflow");

        }
        data[++top] = x;
    }

    int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack underflow");
        }
        return data[top--];
    }

    int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack underflow");
        }
        return data[top];
    }
}


