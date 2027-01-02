class Solution{
    public int secondHighest(String s){
        boolean[] seen=new boolean[10];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>='0'&&c<='9')seen[c-'0']=true;
        }
        int count=0;
        for(int i=9;i>=0;i--){
            if(seen[i]){
                count++;
                if(count==2)return i;
            }
        }
        return -1;
    }
}