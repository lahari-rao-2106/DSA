class Solution{
    public String resultingString(String s){
        char[] arr=new char[s.length()];
        int top=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(top>0){
                int diff=Math.abs(arr[top-1]-c);
                if(diff==1||diff==25){
                    top--;
                    continue;
                }
            }
            arr[top++]=c;
        }
        return new String(arr,0,top);
    }
}
