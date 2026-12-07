class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ls=new ArrayList<>();
        int i=0;
        int m=target.length;
        int count=1;
        while(i<m || count<=target[m-1]){
            if(target[i]==count){
                ls.add("Push");
                i++;
            }else{
                ls.add("Push");
                ls.add("Pop");
            }
            count++;
        }
        return ls;
        
    }
}