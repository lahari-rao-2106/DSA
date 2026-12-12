class MyStack{
    Queue<Integer> q=new ArrayDeque<>();
    public void push(int x){
         /*
      -->push the new element into queue 2 
      --> move Q1 elements into Q2
      --> swap Q1<->Q2 elements with each other 
      */
        q.offer(x);
        for(int i=0;i<q.size()-1;i++)q.offer(q.poll());
    }
    public int pop(){
        return q.poll();
    }
    public int top(){
        return q.peek();
    }
    public boolean empty(){
        return q.isEmpty();
    }
}