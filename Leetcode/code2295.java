class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>hs=new HashMap<>();
        int n=operations.length;
        int n1=nums.length;
        for(int i=0;i<n1;i++){
            hs.put(nums[i],i);
        }
        for(int i=0;i<n;i++){
            int replace=operations[i][0];
            int val=operations[i][1];
            int index=hs.get(replace);
            nums[index]=val;
            hs.put(val,index);
        }
        // for(int i=0;i<n1;i++){
        //     nums[i]=ls.get(i);
        // }
        return nums;
    }
}