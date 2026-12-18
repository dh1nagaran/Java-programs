class FreqStack {
    HashMap<Integer, Integer> freq = new HashMap<>();
    HashMap<Integer, Stack<Integer>> group = new HashMap<>();
    int maxFreq = 0;
    public FreqStack() {

    }
    public void push(int val) {
        int f = freq.getOrDefault(val, 0) + 1;
        freq.put(val, f);
        maxFreq = Math.max(maxFreq, f);
        group.putIfAbsent(f, new Stack<>());
        group.get(f).push(val);
    }
    public int pop() {
        Stack<Integer> st = group.get(maxFreq);
        int val = st.pop();
        freq.put(val, freq.get(val) - 1);
        if (st.isEmpty()) {
            maxFreq--;
        }
        return val;
    }
}
