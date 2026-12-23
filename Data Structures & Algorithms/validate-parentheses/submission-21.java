class Solution {

/*
I'm thinking of using Stack to keep track of the order. and so i'm going to need to have a kind of dictionary, from a Map. with the corresponding brack opening and closing one. i'm going to insert into the map if it's an opening one, if it's a closing one, i'm gonna pop the stack to get the last inserted.

At the end i have to be sure that my stack is empty.


time: O(n) where n is the length of the input, we are going to run through all the input.
space: O(n) in worst case we are going to store all the input in the stack. Else if for succes case we are going to have O(logn) 

*/

/*
([{}])
   ^

stack=([{

map= [{']','['}, {')','('}, {'}','{'}]
*/

public boolean isValid(String s) {

	Stack<Character> stack = new Stack<>();
	Map<Character,Character> referential = this.initRef();

	// tradeoff using toCharArray instead of pointer and charAt, memory consuming but more maintanable
	for(char c: s.toCharArray()) {
		if(!referential.containsKey(c)) {
			stack.push(c);
			continue;
		}
		if(stack.isEmpty() || referential.get(c) != stack.pop()) {
			return false;
		}
	}
    
	return stack.isEmpty();
}

private Map<Character,Character> initRef() {
	Map<Character,Character> referential = new HashMap<>();

	referential.put(']', '[');
	referential.put(')', '(');
	referential.put('}', '{');

	return referential;
}

}
