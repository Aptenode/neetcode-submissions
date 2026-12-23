class MinStack {

    /*
        time=O(1)
        space=O(1)
        
        curr=[2,1]
        min =[1,1]
    */

    Stack<Integer> main = new Stack<Integer>();
    Stack<Integer> min = new Stack<Integer>();
    
    public MinStack() {
        
    }
    
    /*
        1,2,0
        main=[0,2,1]
        min =[0,1,1]
    */

    public void push(int val) {
        main.push(val);

        int minValue = val; 
        if(!min.isEmpty()) {
            minValue = Math.min(minValue, min.peek());
        }
        min.push(minValue);
    }
    

    /*
        1,2,0
        main=[2,1]
        min =[1,1]
    */
    public void pop() {
        main.pop();
        min.pop();
    }
     /*
        1,2,0
        main=[2,1]
        min =[1,1]
    */
    public int top() {
        return main.peek();
    }
    
    public int getMin() {
        return min.peek();
    }
}
