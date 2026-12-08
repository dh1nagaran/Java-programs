class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sums[]=new long[n];
        long sum=0;
        int index=n;
        long min=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            sums[i]=sum;
        }
        for(int i=0;i<n;i++){
            long left=sums[i]/(i+1);
            long right=(i==n-1?0:(sum-sums[i])/((n-1)-i));
            long total=Math.abs(left-right);
            if(min>total){
                index=i;
                min=total;
               if(min==0)return i; 
            }
        }
        return index;    
    }
}
