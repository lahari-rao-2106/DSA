class Solution {
    public String replaceDigits(String s) {
        char[] arr=s.toCharArray();
        int i=0,j=1;
        while(j<arr.length){
            arr[j]=(char)(arr[i]+(arr[j]-'0'));
            i+=2;
            j+=2;
        }
        return new String(arr);
    }
}