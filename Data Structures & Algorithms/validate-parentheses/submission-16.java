class Solution {
public boolean isValid(String s) {
	Map<Character, Character> dictionary = new HashMap<>();
	dictionary.put('}', '{');
	dictionary.put(')', '(');
	dictionary.put(']', '[');	


	Stack<Character> stack = new Stack<>();
	

	//))
	//
	//

	for(char c: s.toCharArray()) {
		if(!dictionary.containsKey(c)) {
			stack.push(c);
			continue;
		}		
		if (stack.isEmpty() || stack.pop() != dictionary.get(c)) {
			return false;
		}
	}

	return stack.isEmpty();
}
}
