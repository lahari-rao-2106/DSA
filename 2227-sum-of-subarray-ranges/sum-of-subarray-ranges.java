class Solution{
    public long subArrayRanges(int[] nums){
        return process(nums,true)-process(nums,false);
    }
    long process(int[] nums,boolean max){
        int n=nums.length;
        Deque<Integer> st=new ArrayDeque<>();
        long ans=0;
        for(int i=0;i<=n;i++){
            while(!st.isEmpty()&&(i==n||(max?nums[st.peek()]<nums[i]:nums[st.peek()]>nums[i]))){
                int mid=st.pop();
                int left=st.isEmpty()?-1:st.peek();
                ans+=(long)(mid-left)*(i-mid)*nums[mid];
            }
            if(i<n)st.push(i);
        }
        return ans;
    }
}