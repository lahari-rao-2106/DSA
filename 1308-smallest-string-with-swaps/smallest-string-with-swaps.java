import java.util.*;
class Solution{
    int[] parent,rank;
    int find(int x){
        if(parent[x]!=x)parent[x]=find(parent[x]);
        return parent[x];
    }
    void union(int a,int b){
        int x=find(a),y=find(b);
        if(x==y)return;
        if(rank[x]<rank[y])parent[x]=y;
        else if(rank[x]>rank[y])parent[y]=x;
        else{
            parent[y]=x;
            rank[x]++;
        }
    }
    public String smallestStringWithSwaps(String s,List<List<Integer>> pairs){
        int n=s.length();
        parent=new int[n];
        rank=new int[n];
        for(int i=0;i<n;i++)parent[i]=i;
        for(List<Integer> p:pairs)union(p.get(0),p.get(1));
        Map<Integer,PriorityQueue<Character>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int root=find(i);
            map.computeIfAbsent(root,z->new PriorityQueue<>()).offer(s.charAt(i));
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++)ans.append(map.get(find(i)).poll());
        return ans.toString();
    }
}