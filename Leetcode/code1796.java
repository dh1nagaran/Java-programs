class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer>ts=new TreeSet<>();
        for(char c:s.toCharArray()){
            if(Character.isDigit(c))ts.add((int)c-'0');
        }
        int count=1;
        int m=ts.size();
        for(int n:ts){
            if(count==m-1)return n;
            count++;
        }
        return -1;   
    }
}
