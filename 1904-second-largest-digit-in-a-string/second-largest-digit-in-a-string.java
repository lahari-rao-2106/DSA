class Solution{
    public int secondHighest(String s){
        TreeSet<Integer> set=new TreeSet<>(Collections.reverseOrder());
        for(char c:s.toCharArray()){
            if(c>='0'&&c<='9')set.add(c-'0');
        }
        if(set.size()<2)return -1;
        Iterator<Integer> it=set.iterator();
        it.next();
        return it.next();
    }
}