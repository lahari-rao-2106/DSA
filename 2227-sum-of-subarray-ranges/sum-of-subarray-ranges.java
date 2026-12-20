class Solution{
    public long subArrayRanges(int[] nums){
        return sumMax(nums)-sumMin(nums);
    }
    long sumMax(int[] nums){
        long ans=0;
        for(int i=0;i<nums.length;i++){
            int max=nums[i];
            for(int j=i;j<nums.length;j++){
                max=Math.max(max,nums[j]);
                ans+=max;
            }
        }
        return ans;
    }
    long sumMin(int[] nums){
        long ans=0;
        for(int i=0;i<nums.length;i++){
            int min=nums[i];
            for(int j=i;j<nums.length;j++){
                min=Math.min(min,nums[j]);
                ans+=min;
            }
        }
        return ans;
    }
}