class Solution{
    public int[][] validArrangement(int[][] pairs){
        Map<Integer,List<Integer>> adj=new HashMap<>();
        Map<Integer,Integer> in=new HashMap<>(),out=new HashMap<>(),idx=new HashMap<>();
        for(int[] p:pairs){
            adj.computeIfAbsent(p[0],k->new ArrayList<>()).add(p[1]);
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
        Stack<Integer> st=new Stack<>();
        List<Integer> route=new ArrayList<>();
        st.push(start);
        while(!st.isEmpty()){
            int u=st.peek();
            int i=idx.getOrDefault(u,0);
            List<Integer> list=adj.get(u);
            if(list!=null&&i<list.size()){
                st.push(list.get(i));
                idx.put(u,i+1);
            }else{
                route.add(st.pop());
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