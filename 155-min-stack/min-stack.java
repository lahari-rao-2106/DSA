class MinStack{
    Stack<Integer> main_stack=new Stack<>();
    Stack<Integer> min_stack=new Stack<>();

    public MinStack(){
    }

    public void push(int value){
        main_stack.push(value);
        if(min_stack.isEmpty()||value<=min_stack.peek())
            min_stack.push(value);
    }

    public void pop(){
        int removed=main_stack.pop();
        if(removed==min_stack.peek())
            min_stack.pop();
    }

    public int top(){
        return main_stack.peek();
    }

    public int getMin(){
        return min_stack.peek();
    }
}