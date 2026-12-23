class Solution {

/*
I'm thinking of using a graph.
First we have to init the adjacency list. so we are running through each word and each letter once. to add it in the Map<Character, List<Character>>. After we have to run through each two word, one after one to compare the first different char.
And register them in the adjacency map, for each verstice from word1, we register the edge from word2.
At the end we run through the map, and with a Map<Character, Boolean> we are going to construct the alphabet in reverse order order, and return "" if there is a cycle in it.
At the end we reverse the alphabet before return it.


time: O(s) where s is the nb of words chars. We are running again on them once, to fill the adjacency list. After we are running through all the map, and reverse the stringbuilder. But because it's going to manage only lower case the run of the adjacency is fix at 26 V. So in fact we have to run on all chars so O(n).
space: O(1) Due to the fact that we handle only lowercase the size of the adjacency map or the map to detect cycle is fix with a size max to 26, the recursivity due to graph run is fix as a nb of call in the call stack to 26 too. So we have O(1) in terme of space.

*/

private final static boolean VALIDE = true;
private final static boolean INVALIDE = false;


/*
"hrn","hrf","er","enn","rfnn"
         ^

adj= [{h,()}{r,()}{n,()}{f,()}{e,()}]

*/


public String foreignDictionary(String[] words) {
	Map<Character, List<Character>> adjacency = this.initAdjacency(words);

	if(this.fillAdjacency(words, adjacency) == INVALIDE) {
		return "";
	}


	StringBuilder builder = new StringBuilder();
	Map<Character, Boolean> visited = new HashMap<>();

	

	for(Map.Entry<Character, List<Character>> element: adjacency.entrySet()) {
		char node = element.getKey();

		if (this.dfs(adjacency, node, visited, builder) == INVALIDE) {
			return "";
		}
	}

	

	return builder.reverse().toString();
    
}

/*

adj= [{h,(e)}{r,(n)}{n,(f)}{f,()}{e,(r)}]
       1  2   4  5   6  7    8    2  3
vis= [{h,(VALIDE)}{e,(VALIDE)},{r,(VALIDE)},{n,(VALIDE)},{f,(VALIDE)}]

builder=fnreh

*/

private boolean dfs(Map<Character, List<Character>> adjacency, char node, Map<Character, Boolean> visited, StringBuilder builder) {

	if(visited.containsKey(node)) {
		return visited.get(node);
	}

	visited.put(node, INVALIDE);
	

	for(char edge: adjacency.get(node)) {
		if(this.dfs(adjacency, edge, visited, builder) == INVALIDE) {
			return INVALIDE;
		}
	}

	visited.put(node, VALIDE);
	builder.append(node);
	return VALIDE;
}


/*
"hrn","hrf","er","enn","rfnn"
  0     1    2     3     4    
  

word1=hrn
      ^
word2=hrf
      ^
      012

adj= [{h,(e)}{r,(n)}{n,(f)}{f,()}{e,(r)}]

*/

private boolean fillAdjacency(String[] words, Map<Character, List<Character>> adjacency) {

	for(int i = 0; i < words.length; i++) {
		if(i + 1 >= words.length) {
			continue;
		}

		String word1 = words[i];
		String word2 = words[i + 1];

		if(word1.length() > word2.length() && word1.startsWith(word2)) {
			return INVALIDE;
		}
		
		int minLength = Math.min(word1.length(), word2.length());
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

[{h,()}{r,()}{n,()}{f,()}{e,()}]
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
























