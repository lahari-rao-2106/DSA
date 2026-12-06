class Solution{
    public int[][] validArrangement(int[][] pairs){
        Map<Integer,Stack<Integer>> adj=new HashMap<>();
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
        Stack<Integer> path=new Stack<>();
        List<Integer> route=new ArrayList<>();
        path.push(start);
        while(!path.isEmpty()){
            int u=path.peek();
            Stack<Integer> list=adj.get(u);
            if(list!=null&&!list.isEmpty()){
                path.push(list.pop());
            }else{
                route.add(path.pop());
            }
        }
        int[][] ans=new int[pairs.length][2];
        int k=0;
        for(int i=route.size()-1;i>0;i--){
            ans[k++]=new int[]{route.get(i),route.get(i-1)};
        }
        return ans;
    }
}