
class MinStack {
    Stack<Long> st;
    long min;

    public MinStack() {
        st = new Stack<>();
    }

    public void push(int val) {
        if (st.isEmpty()) {
            min = val;
            st.push(0L);
            return;
        }

        long diff = (long) val - min;
        st.push(diff);

        if (diff < 0) {
            min = val;
        }
    }

    public void pop() {
        long diff = st.pop();

        if (diff < 0) {
            min = min - diff;
        }
    }

    public int top() {
        long diff = st.peek();

        if (diff <= 0) {
            return (int) min;
        }

        return (int) (min + diff);
    }

    public int getMin() {
        return (int) min;
    }
}
