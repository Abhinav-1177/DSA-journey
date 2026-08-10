class MinStack {
    Stack<Integer> s1;
    Stack<Integer> s2;
    public MinStack() {
        s1=new Stack<>();
        s2=new Stack<>();
    }
    
    public void push(int value) {
        if(s1.isEmpty()){
            s1.push(value);
            s2.push(value);
        }else{
            s1.push(value);
            if(s1.peek()<=s2.peek()){
                s2.push(s1.peek());
            }
            else{
                s2.push(s2.peek());
            }

        }

    }
    
    public void pop() {
        s1.pop();
        s2.pop();
    }
    
    public int top() {
        return s1.peek();
    }
    
    public int getMin() {
        return s2.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */