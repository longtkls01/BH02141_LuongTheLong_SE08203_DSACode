
interface StackADT {
    void push(int x);

    int pop();

    int peek();

    boolean isEmpty();
}

class ArrayStackImpl implements StackADT {
    private int[] data;
    private int top = -1;

    ArrayStackImpl(int capacity) {
        data = new int[capacity];
    }

    public void push(int x) {
        if (top == data.length - 1) {
            throw new IllegalStateException("Stack overflow");

        }
        data[++top] = x;
    }

    public int pop() {
        if (top == -1) throw new IllegalStateException("Stack underflow");
        return data[top--];
    }

    public int peek() {
        if (top == -1) throw new IllegalStateException("Stack underflow");
        return data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}