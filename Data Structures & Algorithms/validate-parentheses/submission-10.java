class Solution {
public boolean isValid(String s) {
	if (s.length() % 2 > 0) {
		return false;
	}
	
	Stack<Character> stack = new Stack<>();

	Map<Character, Character> referent = new HashMap<>();
	referent.put(']', '[');
	referent.put(')', '(');
	referent.put('}', '{');

// ( [ { } ] )
//       
	for (Character c: s.toCharArray()) {
		if (!referent.containsKey(c)) {
			stack.push(c);
			continue;
		}
		if (stack.isEmpty() || stack.pop() != referent.get(c)) {
			return false;
		}
	}
	return stack.isEmpty();
}  
}





































// public boolean isValid(String s) {
//         if (s.length() % 2 != 0) {
//             return false;
//         }   

//         // ( [ { } ] )
//         // ( [ { 
//         Stack<Character> stack = new Stack<>();
//         Map<Character, Character> ref = new HashMap<>();
//         ref.put(']', '[');
//         ref.put(')', '(');
//         ref.put('}', '{');
        
//         for (char c : s.toCharArray()) {
//             if (!ref.containsKey(c)) {
//                 stack.push(c);
//                 continue;
//             }

//             if (stack.isEmpty() || stack.pop() != ref.get(c)) {
//                 return false;
//             }
//         }
//         return stack.isEmpty();
//     }
