class Solution{
    public long minimumCost(int[] nums,int[] cost,int k){
        int n=nums.length;
        long[] a=new long[n+1],b=new long[n+1];
        for(int i=0;i<n;i++){
            a[i+1]=a[i]+nums[i];
            b[i+1]=b[i]+cost[i];
        }
        long[] dp=new long[n+1];
        Arrays.fill(dp,Long.MAX_VALUE);
        dp[0]=0;
        for(int i=0;i<n;i++){
            if(dp[i]==Long.MAX_VALUE)continue;
            for(int j=i;j<n;j++){
                long x=a[j+1]*(b[j+1]-b[i]);
                long y=(long)k*(b[n]-b[i]);
                dp[j+1]=Math.min(dp[j+1],dp[i]+x+y);
            }
        }
        return dp[n];
    }
}