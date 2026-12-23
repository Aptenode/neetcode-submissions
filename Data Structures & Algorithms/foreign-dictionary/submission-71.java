class Solution {

/*     
    time: O(s+V+E)
    space: O(V+E)


"hrn","hrf","er","enn","rfnn"
                  ^     ^

h -> e -> r  -> n -> f
^
//visited
h ->
e -> 
r -> 
n -> 
f -> 

builder=""
*/

private final boolean VALIDE = true;
private final boolean INVALIDE = false;

public String foreignDictionary(String[] words) {
	Map<Character, List<Character>> adjacency = initAdjacency(words);
	if(fillAdjacency(words, adjacency) == INVALIDE) {
		return "";
	}
	Map<Character, Boolean> visited = new HashMap<>();
	StringBuilder builder = new StringBuilder();

	for(Map.Entry<Character, List<Character>> element : adjacency.entrySet()) {
		Character node = element.getKey();
		if(dfs(node, adjacency, visited, builder) == INVALIDE) {
			return "";
		}
	}

	return builder.reverse().toString();
}


/*
h -> e -> r  -> n -> f
^
//visited
h ->true
e ->true
r ->true 
n -> true
f -> true

builder="fnreh"
*/

private boolean dfs(Character node, Map<Character, List<Character>>  adjacency, Map<Character, Boolean> visited, StringBuilder builder) {
	if(visited.containsKey(node)) {
		return visited.get(node);
	}
	visited.put(node, false);

	for(char edge : adjacency.get(node)) {
		if(dfs(edge, adjacency, visited, builder) == INVALIDE) {
			return INVALIDE;
		}
	}

	builder.append(node);
	visited.put(node, true);
	return VALIDE;
}


/*
"hrn","hrf","er","enn","rfnn"
                         ^     ^
 0     1     2     3      4

//h -> e -> r  -> n -> f
h -> e
e -> r
r -> n
n -> f
f -> 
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
			return INVALIDE;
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

	return VALIDE;
}


/*
"hrn","hrf","er","enn","rfnn"
       ^
h ->
r->
n->
*/
private Map<Character, List<Character>> initAdjacency(String[] words) {
	Map<Character, List<Character>> adjacency = new HashMap<>();

	for(String word: words) {
		for(char c : word.toCharArray()) {
			adjacency.putIfAbsent(c, new ArrayList<>());
		}
	}

	return adjacency;
}

}
