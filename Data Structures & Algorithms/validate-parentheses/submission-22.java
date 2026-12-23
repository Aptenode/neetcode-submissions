class Solution {

/*

time: O(n)
space: O(n)

][)(}{

s=[(
    ^

stack="[("

*/

public boolean isValid(String s) {
	if(s.length() < 2) {
		return false;
	}

	Map<Character, Character> dico = this.initDico();

	Stack<Character> stack = new Stack<>();

	for(char c: s.toCharArray()) {
		if(!dico.containsKey(c)) {
			stack.push(c);
			continue;
		}
		if(stack.isEmpty() || dico.get(c) != stack.peek()) {
			return false;
		}

		stack.pop();
		
	}

	return stack.isEmpty();
}

private Map<Character, Character> initDico() {
	Map<Character, Character> dico = new HashMap<>();

	dico.put('}', '{');
	dico.put(')', '(');
	dico.put(']', '[');

	return dico;
}
}
