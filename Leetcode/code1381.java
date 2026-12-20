class CustomStack {
    int size=0;
    Stack<Integer>st=new Stack<>();
    public CustomStack(int maxSize) {
        size=maxSize;
    }
    
    public void push(int x) {
        if(size==st.size())return;
        st.push(x);
    }
    
    public int pop() {
        if(0==st.size())return -1;
        return st.pop();
    }
    
    public void increment(int k, int val) {
        int i=0;
        while(i<k&&i<size&&i<=st.size()-1){
            int val2=st.get(i)+val;
            st.set(i,val2);
            i++;
        }
    }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */20-12-2026