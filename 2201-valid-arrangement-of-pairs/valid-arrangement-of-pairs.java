class Solution{
    Map<Integer,Stack<Integer>> adj=new HashMap<>();
    List<int[]> ans=new ArrayList<>();
    public int[][] validArrangement(int[][] pairs){
        Map<Integer,Integer> in=new HashMap<>(),out=new HashMap<>();
        for(int[] p:pairs){
            adj.computeIfAbsent(p[0],k->new Stack<>()).push(p[1]);
            out.put(p[0],out.getOrDefault(p[0],0)+1);
            in.put(p[1],in.getOrDefault(p[1],0)+1);
        }
        int start=pairs[0][0];
        for(int x:out.keySet()){
            if(out.get(x)-in.getOrDefault(x,0)==1){
                start=x;
                break;
            }
        }
        dfs(start);
        Collections.reverse(ans);
        return ans.toArray(new int[0][]);
    }
    void dfs(int u){
        Stack<Integer> st=adj.get(u);
        while(st!=null&&!st.isEmpty()){
            int v=st.pop();
            dfs(v);
            ans.add(new int[]{u,v});
        }
    }
}