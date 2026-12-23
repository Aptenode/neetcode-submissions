class Solution {

private final static boolean VISITED = true;
private final static boolean DONE = false;

//["zr","ot"]
//zotr//zort//trzo//rtzo

//[{z, (o)},{r, ()},{o, ()},{t, ()}]

public String foreignDictionary(String[] words) {
 	Map<Character, List<Character>> adjency = this.initAdjencyList(words);
	StringBuilder result = new StringBuilder();
	Map<Character, Boolean> path = new HashMap<>();

	if(!this.fillAdjencyList(words,adjency)) {
		return "";
	}	

	for(char node: adjency.keySet()) {
		if(this.dfs(adjency, path, result, node)) {
			//there is a cycle in the graph
			return "";
		}
	}
   	return result.reverse().toString();
}

//[{z, (o)},{r, ()},{o, ()},{t, ()}]
//                           1
//path=[{z, false}, {o, false}, {r, false},{t, false}]
//result=ozrt

private boolean dfs(Map<Character, List<Character>> adjency, Map<Character, Boolean> path, StringBuilder result, char node) {
	if(path.containsKey(node)) {
		return path.get(node);
	}
	path.put(node, VISITED);

	for(char edge: adjency.get(node)) {
		if(this.dfs(adjency, path, result, edge)) {
			return true;
		}
	}
	result.append(node);
	path.put(node, DONE);

	return false;
}


//["zr","ot"]
//zotr//zort//trzo//rtzo

//[{z, (o)},{r, ()},{o, ()},{t, ()}]
private boolean fillAdjencyList(String[] words, Map<Character, List<Character>> adjency) {
	
	for(int i = 0; i < words.length; i++) {
		if(i + 1 >= words.length) {
			continue;
		}
		String word1 = words[i];
		String word2 = words[i + 1];
		int minLength = Math.min(word1.length(), word2.length());
		//not sure about the '='
		if(word1.length() > word2.length() && word1.substring(0, minLength).equals(word2) ) {
			return false;
		}
		
		for(int j = 0; j < minLength; j++) {
			char w1Char = word1.charAt(j);
			char w2Char = word2.charAt(j);
			if(w1Char != w2Char) {
				adjency.get(w1Char).add(w2Char);
                break;
			}
		}
	}

	return true;
}




private Map<Character, List<Character>> initAdjencyList(String[] words) {
	Map<Character, List<Character>> adjency = new HashMap<>();


	for(String word: words) {
		for(char c: word.toCharArray()) {
			adjency.putIfAbsent(c, new ArrayList<>());
		}
	}

	return adjency;
}
}
