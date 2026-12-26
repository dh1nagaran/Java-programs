class Solution {
    public int minSwaps(String s) {
        Stack<Character>st=new Stack<>();
        int open=0;
        for(char c:s.toCharArray()){
            if(!st.isEmpty()&&st.peek()=='[' &&c==']'){
                st.pop();
                open--;
            }else if(c=='[') {
                st.push(c);
                open++;
            }else st.push(c); 
        }
        return (open+1)/2;
        
    }
}
