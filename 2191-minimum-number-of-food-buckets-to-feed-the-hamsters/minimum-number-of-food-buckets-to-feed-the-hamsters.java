class Solution{
    public int minimumBuckets(String hamsters){
        StringBuilder s=new StringBuilder(hamsters);
        int n=s.length(),count=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='H'){
                if(i>0&&s.charAt(i-1)=='B')continue;
                if(i+1<n&&s.charAt(i+1)=='.'){
                    s.setCharAt(i+1,'B');
                    count++;
                }else if(i>0&&s.charAt(i-1)=='.'){
                    s.setCharAt(i-1,'B');
                    count++;
                }else return -1;
            }
        }
        return count;
    }
}