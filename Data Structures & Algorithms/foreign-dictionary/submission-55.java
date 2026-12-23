class Solution {

/*
I'm thinking of using topological sort with dfs. I'm gonna use a Map<Character, List<Character>> to store the vertex and edges, And so the strategy, is to register all letter first with one loop. With a second run, ze are going to defined the edges depends of the rules, if word1 and word2 have the same prefix but word1 is longer than word2 i'm gonna return ''. after the adjacency list create I'm gonna run through all the map key and  i'm gonna use a dfs run, to create the string with a string builder, and so i'm gonna use another Map<Character, Boolean> to store the state of visited node and avoid the cycle in the graph.

time: O(V+E) i'm gonna run through each word 1 time to create the adjacency list. so V is the number of vertex corresponding of the number of word so O(V)' We are going to run again through all the input one more time to fill the adjacency list and definied the weight of each letter, so it's O(V) again. At the the end we are going to run through our map and recursively run through our graph so it's O(V+E) where V is the number of vertex and E the number of edges.at the end with the StringBuilder we are going to reverse the order so it's O(V) where n is the number of letter of the alphabet corresponding to the number of Vertex of our graph.

space: O(1): Because of the constrains of using only letter the size of the two Map have a fixe size of the nb of English letter. In addition the stringBuilder is going to have a limited size. on the same for the nb of call in the call stack due to recursivity it's limited  
*/

private final static boolean VISITED = true;
private final static boolean DONE = false;

public String foreignDictionary(String[] words) {

	Map<Character, List<Character>> ajdacency = this.initAdjacency(words);
	StringBuilder builder = new StringBuilder();
	Map<Character, Boolean> visited = new HashMap<>();

	if (!this.fillAdjacency(words, ajdacency)) {
  		return "";
	}

	for(Map.Entry<Character, List<Character>> element : ajdacency.entrySet()) {
		char node = element.getKey();

		if(this.dfs(node, ajdacency, visited, builder)) {
			return "";
		}
	}


	return builder.reverse().toString();
	    
}
/*

[{h,(e)},{r,(n)},{n,(f)},{f,()},{e,(r)}]
                                   1
[{h, DONE}{e, DONE}{r, DONE}{n, DONE}{f, DONE}]
builder='fnreh'
hernf
*/


private boolean dfs(char node, Map<Character, List<Character>> ajdacency, Map<Character, Boolean> visited, StringBuilder builder) {

	if(visited.containsKey(node)) {
		return visited.get(node);
	}

	visited.put(node, VISITED);

	for(char edge: ajdacency.get(node)) {
		if(this.dfs(edge, ajdacency, visited, builder)) {
			return VISITED;
		}

	}

	builder.append(node);
	visited.put(node, DONE);
	return DONE;
}

/*

["hrn","hrf","er","enn","rfnn"]
                    1     2 
   0     1    2     3     4

[{h,(e)},{r,(n)},{n,(f)},{f,()},{e,(r)}]


*/

private boolean fillAdjacency(String[] words, Map<Character, List<Character>> ajdacency) {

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
				ajdacency.get(c1).add(c2);
				break;
   			}
		}

	}

	return true;

}

/*
["hrn","hrf","er","enn","rfnn"]
              ^

[{h,()},{r,()},{n,()},{f,()},{e,()}]

*/

private Map<Character, List<Character>> initAdjacency(String[] words) {

	Map<Character, List<Character>> result = new HashMap<>();
	
	for(String word: words) {
		// tradeoff to use toCharArray, instead of using pointer, more memory consuming but more maintainable
		for(char c: word.toCharArray()) {
			result.putIfAbsent(c, new ArrayList<>());
		}
	}

	return result;
}

}







