import java.util.Arrays;
class Solution{
public int longestArithmetic(int[] nums){
int n=nums.length;
if(n<=2)return n;
int[] left=new int[n];
int[] right=new int[n];
Arrays.fill(left,2);
Arrays.fill(right,2);
left[0]=1;
right[n-1]=1;
int ans=2;
for(int i=2;i<n;i++){
if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
left[i]=left[i-1]+1;
}
ans=Math.max(ans,left[i]);
}
for(int i=n-3;i>=0;i--){
if(nums[i+1]-nums[i]==nums[i+2]-nums[i+1]){
right[i]=right[i+1]+1;
}
ans=Math.max(ans,right[i]);
}
ans=Math.max(ans,right[1]+1);
ans=Math.max(ans,left[n-2]+1);
for(int i=1;i<n-1;i++){
ans=Math.max(ans,left[i-1]+1);
ans=Math.max(ans,right[i+1]+1);
long sum=(long)nums[i-1]+nums[i+1];
if((sum&1L)==0L){
long mid=sum>>1;
long d=mid-nums[i-1];
int len=3;
if(i-2>=0&&(long)nums[i-1]-nums[i-2]==d){
len+=left[i-1]-1;
}
if(i+2<n&&(long)nums[i+2]-nums[i+1]==d){
len+=right[i+1]-1;
}
ans=Math.max(ans,len);
}
}
return ans;
}
}