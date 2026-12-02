import java.util.*;
class Solution{
    int[] parent;
    int find(int x){
        if(parent[x]!=x)parent[x]=find(parent[x]);
        return parent[x];
    }
    void union(int a,int b){
        parent[find(a)]=find(b);
    }
    public String smallestStringWithSwaps(String s,List<List<Integer>> pairs){
        int n=s.length();
        parent=new int[n];
        for(int i=0;i<n;i++)parent[i]=i;
        for(List<Integer> p:pairs)union(p.get(0),p.get(1));
        Map<Integer,TreeMap<Character,Integer>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int root=find(i);
            TreeMap<Character,Integer> freq=map.computeIfAbsent(root,z->new TreeMap<>());
            freq.put(s.charAt(i),freq.getOrDefault(s.charAt(i),0)+1);
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            TreeMap<Character,Integer> freq=map.get(find(i));
            char c=freq.firstKey();
            ans.append(c);
            if(freq.get(c)==1)freq.remove(c);
            else freq.put(c,freq.get(c)-1);
        }
        return ans.toString();
    }
}