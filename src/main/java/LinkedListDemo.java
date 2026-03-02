public class LinkedListDemo {
    public static void main(String[] args) {
        MyList ml = new MyList();
        ml.addLast(1);
        ml.addLast(2);
        ml.addLast(3);
        ml.traverse();
        ml.deleteLast();
        ml.traverse();
    }
}