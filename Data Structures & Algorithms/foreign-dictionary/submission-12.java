class Solution {
public String foreignDictionary(String[] words) {
	StringBuilder result = new StringBuilder();

//	"hrn","hrf","er","enn","rfnn"
//	"hernf

	Map<Character, List<Character>> adjency = this.initAdjencyList(words);
	Map<Character, Boolean> path = new HashMap<>();

	if (!this.fillAdjencyList(words, adjency)) {
		return "";
	}
	
//      [{h, (e)}, {r, (n)}, {n, ()}, {f, ()}, {e, (r)}, {n, (f)}]
	for(char node: adjency.keySet()) {
		if(this.dfs(node, adjency, path, result)) {
			return "";
		}
		
	}
	//result= fnreh
	//hernf

	return result.reverse().toString();
}

//      [{h, (e)}, {r, (n)}, {n, (f)}, {f, ()}, {e, (r)}]
//                                                        1
//path[{h, false}, {e, false}, {r, false}, {n, false}, {f, false}]
//result= fnreh
private boolean dfs(char node, Map<Character, List<Character>> adjency, Map<Character, Boolean> path, StringBuilder result) {
	if(path.containsKey(node)) {
		return path.get(node);
	}

	path.put(node, true);

	for(char edge: adjency.get(node)) {
		if (dfs(edge, adjency, path, result)) {
			return true;
		}
	}
	
	result.append(node);
	path.put(node, false);

	return false;
}


// "hrn","hrf","er","enn","rfnn"
// [{h, ()}, {r, ()}, {n, ()}, {f, ()}, {e, ()}, {n, ()}]


private Map<Character, List<Character>> initAdjencyList(String[] words) {
	Map<Character, List<Character>> adjency = new HashMap<>();

	for(String word: words) {
		for(char c : word.toCharArray()) {
			adjency.putIfAbsent(c, new ArrayList<>());
		}
	}

	return adjency;	
}


// "hrn","hrf","er","enn","rfnn"
// [{h, (e)}, {r, (n)}, {n, ()}, {f, ()}, {e, (r)}, {n, (f)}]
private boolean fillAdjencyList(String[] words, Map<Character, List<Character>> adjency) {

	for(int i = 0; i < words.length; i++) {
		if(i + 1 >= words.length) {
			continue;
		}
		String word1 = words[i];
		String word2 = words[i + 1];
		int minLength = Math.min(word1.length(), word2.length());
		if (word1.length() > word2.length() && word1.substring(0, minLength).equals(word2)) {
			return false;
		}
		for(int j = 0; j < minLength; j++) {
			char c1 = word1.charAt(j);
			char c2 = word2.charAt(j);
			if (c1 != c2) {
				adjency.get(c1).add(c2);
                break;
			}
		}
	}

	return true;
}
}
