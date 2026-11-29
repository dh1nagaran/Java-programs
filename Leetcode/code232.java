class MyQueue {
    Stack<Integer> st = new Stack<>();
    Stack<Integer> st2 = new Stack<>();

    public MyQueue() {
    }

    public void push(int x) {
        st.push(x);
    }

    public int pop() {
        if (st.isEmpty()) return -1;

        while (!st.isEmpty()) {
            st2.push(st.pop());
        }

        int last = st2.pop();

        while (!st2.isEmpty()) {
            st.push(st2.pop());
        }

        return last;
    }

    public int peek() {
        if (st.isEmpty()) return -1;

        while (!st.isEmpty()) {
            st2.push(st.pop());
        }

        int last = st2.peek();

        while (!st2.isEmpty()) {
            st.push(st2.pop());
        }
        return last;
    }

    public boolean empty() {
        return st.isEmpty();
    }
}