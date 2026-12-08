class Solution{
    public int minimumAverageDifference(int[] nums){
        int n=nums.length;
        long[] pre=new long[n];
        pre[0]=nums[0];
        for(int i=1;i<n;i++)pre[i]=pre[i-1]+nums[i];
        long total=pre[n-1],min=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            long a=pre[i]/(i+1);
            long b=i==n-1?0:(total-pre[i])/(n-i-1);
            long diff=Math.abs(a-b);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}