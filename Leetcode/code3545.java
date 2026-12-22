class Solution {
    public int minDeletion(String s, int k) {
        int chars[]=new int[26];
        HashSet<Character>hs=new HashSet<>();
        for(char c:s.toCharArray()){
            int num=(int)c-'a';
            hs.add(c);
            chars[num]++;
        }
        if(hs.size()==k)return 0;
        Arrays.sort(chars);
        int sum=0;
        for(int i=25-k;i>=0;i--){
            sum+=chars[i];
        }
        return sum;    
    }
}