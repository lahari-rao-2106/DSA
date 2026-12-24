class Solution{
    public int bulbSwitch(int n){
        int low=0,high=31623,ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if((long)mid*mid<=n){
                ans=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }
}