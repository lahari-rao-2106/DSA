class Solution{
    public int minimumAverageDifference(int[] nums){
        int n=nums.length;
        long[] left=new long[n],right=new long[n];
        left[0]=nums[0];
        for(int i=1;i<n;i++)left[i]=left[i-1]+nums[i];
        right[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--)right[i]=right[i+1]+nums[i];
        long min=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            long a=left[i]/(i+1);
            long b=i==n-1?0:right[i+1]/(n-i-1);
            long diff=Math.abs(a-b);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}