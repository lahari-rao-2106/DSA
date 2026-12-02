import java.util.*;
class Solution{
    public String smallestStringWithSwaps(String s,List<List<Integer>> pairs){
        int n=s.length();
        List<Integer>[] graph=new ArrayList[n];
        for(int i=0;i<n;i++)graph[i]=new ArrayList<>();
        for(List<Integer> p:pairs){
            int a=p.get(0),b=p.get(1);
            graph[a].add(b);
            graph[b].add(a);
        }
        boolean[] visited=new boolean[n];
        char[] ans=s.toCharArray();
        for(int i=0;i<n;i++){
            if(visited[i])continue;
            Queue<Integer> q=new LinkedList<>();
            List<Integer> indices=new ArrayList<>();
            List<Character> chars=new ArrayList<>();
            q.offer(i);
            visited[i]=true;
            while(!q.isEmpty()){
                int u=q.poll();
                indices.add(u);
                chars.add(s.charAt(u));
                for(int v:graph[u]){
                    if(!visited[v]){
                        visited[v]=true;
                        q.offer(v);
                    }
                }
            }
            Collections.sort(indices);
            Collections.sort(chars);
            for(int j=0;j<indices.size();j++)ans[indices.get(j)]=chars.get(j);
        }
        return new String(ans);
    }
}