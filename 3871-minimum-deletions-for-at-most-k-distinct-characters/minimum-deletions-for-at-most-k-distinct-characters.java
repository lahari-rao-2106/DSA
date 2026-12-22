class Solution{
    public int minDeletion(String s,int k){
        int[] freq=new int[26];
        for(char c:s.toCharArray())freq[c-'a']++;
        int ans=0;
        for(int i=0;i<26-k;i++){
            int min=Integer.MAX_VALUE,index=-1;
            for(int j=0;j<26;j++){
                if(freq[j]<min){
                    min=freq[j];
                    index=j;
                }
            }
            ans+=min;
            freq[index]=Integer.MAX_VALUE;
        }
        return ans;
    }
}