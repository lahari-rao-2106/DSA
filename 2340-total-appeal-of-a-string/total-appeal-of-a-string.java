class Solution{
    public long appealSum(String s){
        HashMap<Character,Integer> map=new HashMap<>();
        long ans=0,curr=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            int prev=map.getOrDefault(c,-1);
            curr+=i-prev;
            ans+=curr;
            map.put(c,i);
        }
        return ans;
    }
}