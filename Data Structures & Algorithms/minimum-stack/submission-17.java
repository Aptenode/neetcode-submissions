class MinStack {

/*

I'm thinking of using two stack in parallele. One is the basic stack that is going to store basically the values, the second one is the one that is going to store the smallest value of the basic stack. the second stack need to be sync with the first to avoid loosing the track.

[1,2,0]
[1,1,0]

push time: O(1) the cost for insertion in stack is O(1). in fact it's  O(1) * 2 because of the two stack but still O(1).

push space: O(n) where n corresponding to the element we try to insert. in comparison if we tried to insert a list of n element i would cost n in terme space because we are going to store each value.

pop time: O(1) that the cost of poping value from the stack
pop space: O(1) 

top & getMin time: O(1) that the cost of peeking value from the stack
top & getMin space: O(1) 

*/

private Stack<Integer> genericStack = new Stack<>();
private Stack<Integer> minStack = new Stack<>();

public MinStack() {
    
}

/*

gen[1,2,0]
min[1,1,0]

min=0


*/

public void push(int val) {
	genericStack.push(val);
	int min = val;
	if(minStack != null && !minStack.isEmpty()) {
		min = Math.min(minStack.peek(), val);
	}
	minStack.push(min);
}

/*

gen[1,2]
min[1,1]

min=0


*/


public void pop() {
	genericStack.pop();
	minStack.pop();
}

public int top() {
	return genericStack.peek();
}

public int getMin() {
	return minStack.peek();
}
}
