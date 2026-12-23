class Solution {


/*

 ["hrn","hrf","er","enn","rfnn"]

*/

private final static Boolean VISITED = true;
private final static Boolean MANAGED = false;

public String foreignDictionary(String[] words) {

	Map<Character, List<Character>> adjacency = this.initadjacencyList(words);
	StringBuilder builder = new StringBuilder();
	Map<Character, Boolean> path = new HashMap<>();

	if(!this.fillAdjacency(words, adjacency)) {
		return "";
	}


	for(Map.Entry<Character, List<Character>> element : adjacency.entrySet()) {
		Character currentLetter = element.getKey();
		if(this.dfs(adjacency, currentLetter, path, builder)) {
			return "";
		}	
	}

	

	return builder.reverse().toString();
}


/*

[{h,(e)}, {r,(n)}, {n,(f)}, {f,()}, {e,(r)}]
  1
node= h
path[]
buider=
*/

private boolean dfs(Map<Character, List<Character>> adjacency, Character node, Map<Character, Boolean> path, StringBuilder builder) {
	if(path.containsKey(node)) {
		return path.get(node);
	}

	path.put(node, VISITED);

	for(char edge: adjacency.get(node)) {
		if(this.dfs(adjacency, edge, path, builder)) {
			return true;
		}
	}

	path.put(node, MANAGED);
	builder.append(node);

	return false;

}


/*
 ["hrn","hrf","er","enn","rfnn"]
                     1     2
   0      1    2     3     4


[{h,(e)}, {r,(n)}, {n,(f)}, {f,()}, {e,(r)}]

*/

private boolean fillAdjacency(String[] words, Map<Character, List<Character>> adjacency) {
	
	
	for(int i = 0; i < words.length; i++) {
		if(i + 1 == words.length) {
			continue;
		}

		String word1 = words[i];
		String word2 = words[i + 1];
		int minLength = Math.min(word1.length(), word2.length());

		if(word1.length() > word2.length() && word2.equals(word1.substring(0, minLength))) {
			return false;
		}

		for(int j = 0; j < minLength; j++) {
			char c1 = word1.charAt(j);
			char c2 = word2.charAt(j);
			if(c1 != c2) {
				adjacency.get(c1).add(c2);
				break;
			}
		}
	}

	return true;
}


/*
 ["hrn","hrf","er","enn","rfnn"]
   ^
[{h,()}, {r,()}, {n,()}, {f,()}, {e,()}]

*/

private Map<Character, List<Character>> initadjacencyList(String[] words) {
	Map<Character, List<Character>> adjacency = new HashMap<>();


	for(String word: words) {
		//tradeoff, more memory consuming but more readable and maintainable than using pointer with charAt
		for(char c: word.toCharArray()) {
			adjacency.putIfAbsent(c, new ArrayList());
		}
	} 
	return adjacency;
}

}