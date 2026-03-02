public class StackDemo {
    public static void main(String[] args) {
        ArrayStack st = new ArrayStack(5);
        st.push(10);
        st.push(20);
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.size());
    }
}