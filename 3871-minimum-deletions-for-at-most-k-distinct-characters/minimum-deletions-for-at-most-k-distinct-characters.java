class Solution{
    public int minDeletion(String s,int k){
        int[] freq=new int[26];
        for(char c:s.toCharArray())freq[c-'a']++;
        int distinct=0;
        for(int x:freq)if(x>0)distinct++;
        int ans=0;
        while(distinct>k){
            int min=Integer.MAX_VALUE,index=-1;
            for(int i=0;i<26;i++){
                if(freq[i]>0&&freq[i]<min){
                    min=freq[i];
                    index=i;
                }
            }
            ans+=freq[index];
            freq[index]=0;
            distinct--;
        }
        return ans;
    }
}