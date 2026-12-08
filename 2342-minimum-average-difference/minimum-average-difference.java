class Solution{
    public int minimumAverageDifference(int[] nums){
        long total=0,left=0,min=Long.MAX_VALUE;
        int ans=0,n=nums.length;
        for(int x:nums)total+=x;
        for(int i=0;i<n;i++){
            left+=nums[i];
            long a=left/(i+1);
            long b=i==n-1?0:(total-left)/(n-i-1);
            long diff=Math.abs(a-b);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}