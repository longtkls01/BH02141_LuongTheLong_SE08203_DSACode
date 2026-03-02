public class QueueDemo {
    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(4);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println(q.front());
        System.out.println(q.dequeue());
        System.out.println(q.size());
    }
}