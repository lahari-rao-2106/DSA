class Solution{
    public long subArrayRanges(int[] nums){
        int n=nums.length;
        long ans=0;
        int[] max=new int[n],min=new int[n];
        for(int i=0;i<n;i++){
            max[i]=nums[i];
            min[i]=nums[i];
            for(int j=i;j>=0;j--){
                max[j]=Math.max(max[j],nums[i]);
                min[j]=Math.min(min[j],nums[i]);
                ans+=(long)max[j]-min[j];
            }
        }
        return ans;
    }
}