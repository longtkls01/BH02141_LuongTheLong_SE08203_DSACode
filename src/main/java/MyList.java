
public class MyList {
    Node head, tail;

    public MyList() {
        head = tail = null;
    }

    public boolean isEmpty() {
        return (head == null);
    }

    public void add(int x) {
        Node q = new Node(x);
        if (isEmpty()) {
            head = tail = q;
        } else {
            tail.next = q;
            tail = q;
        }
    }

    public void addMany(int[] a) {
        for (int i : a) {
            add(i);

        }
    }

    public void traverse() {
        Node p = head;
        while (p != null) {
            System.out.println(p.info);
            p = p.next;
        }
    }

    void addFirst(int x) {
        Node q = new Node(x);

        if(isEmpty()) {
            head = tail = q;
        }
        else {
            q.next = head;
            head = q;
        }
    }

    void addLast(int x) {
        Node q = new Node(x);

        if(isEmpty()) {
            head = tail = q;
        }
        else {
            tail.next = q;
            tail = q;
        }
    }

    void deleteLast() {
        if (isEmpty()) {
            System.out.println("Empty list: cannot delete");
            return;
        }
        if (head.next == null) {
            head = tail = null;
            return;
        }
        Node previous = null;
        Node temp = head;
        while (temp.next != null) {
            previous = temp;
            temp = temp.next;
        }
        previous.next = null;
        tail = previous;
    }

    boolean search(int x) {
        Node p = head;
        while (p != null) {
            if (p.info == x) return true;
            p = p.next;
        }
        return false;
    }
}