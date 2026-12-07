class Solution{
    public int minimumBuckets(String hamsters){
        char[] arr=hamsters.toCharArray();
        int n=arr.length,count=0;
        for(int i=n-1;i>=0;i--){
            if(arr[i]=='H'){
                if(i<n-1&&arr[i+1]=='B')continue;
                if(i>0&&arr[i-1]=='.'){
                    arr[i-1]='B';
                    count++;
                }else if(i<n-1&&arr[i+1]=='.'){
                    arr[i+1]='B';
                    count++;
                }else return -1;
            }
        }
        return count;
    }
}