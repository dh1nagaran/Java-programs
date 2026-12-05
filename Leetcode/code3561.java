class Solution {
    public String resultingString(String s) {
        Stack<Character>st=new Stack<>();
        for(char c:s.toCharArray()){
            st.push(c);
            int size=st.size()-1; 
                while(size>=1){
                    int num1=st.peek()-'a';
                    int num2=st.get(size-1)-'a';
                    int sum=Math.abs(num1-num2);
                    if(sum==1 || sum==25){
                        st.pop();
                        st.pop();
                        size=st.size();
                    }
                    else break;
                }
        }
        StringBuilder d=new StringBuilder();
        while(!st.isEmpty()){
            d.append(st.pop());
        }
        return d.reverse().toString();
        
    }
}