class Solution{
    public long subArrayRanges(int[] nums){
        return calculate(nums,true)-calculate(nums,false);
    }
    long calculate(int[] a,boolean max){
        int n=a.length;
        int[] st=new int[n+1];
        int top=-1;
        long ans=0;
        for(int i=0;i<=n;i++){
            while(top>=0&&(i==n||(max?a[st[top]]<a[i]:a[st[top]]>a[i]))){
                int mid=st[top--];
                int left=top<0?-1:st[top];
                long count=(long)(mid-left)*(i-mid);
                ans+=count*a[mid];
            }
            if(i<n)st[++top]=i;
        }
        return ans;
    }
}