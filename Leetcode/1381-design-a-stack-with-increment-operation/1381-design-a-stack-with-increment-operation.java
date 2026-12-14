class CustomStack {

    Stack <Integer> stk;
    int maxSize;

    public CustomStack(int maxSize) {
        stk = new Stack<>();
        this.maxSize = maxSize;
    }
    
    public void push(int x) {
        if(stk.size() < maxSize){
            stk.push(x);
        }
    }
    
    public int pop() {
        if(stk.isEmpty()){
            return -1;
        }
        return stk.pop();
    }
    
    public void increment(int k, int val) {
        bottomIncrement(stk, k, val);
    }

    public void bottomIncrement(Stack<Integer> stack, int k, int val){
        if(stack.isEmpty()){
            return;
        }

        int top = stack.pop();

        bottomIncrement(stack, k, val);

        if(stack.size() < k){
            stack.push(top + val);
        } else{
            stack.push(top);
        }
    }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */