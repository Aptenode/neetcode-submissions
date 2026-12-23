class Solution {

/*

I'm thinking of a kind of topological sort. First i'm gonna register all letter of the words in a Map<Character, List<Character>>, to get all the possible letter.
After I'm gonna runn through all the word 2 by 2 to register the weigh of each letter. With pointer i'm running through each char of the two words at the same time. if there is any différence i'm gonna add the char from word2 in the list at the key of the char1 and stop the loop. Before that I have to handle and edge case, if the word1 is longer that word2 but word2 is the prefix of word1 it's gonna be an error.
At the end I have a final loop to run through each element of the map. recursively we are going to run from the first element to all the adjacent char, to construct the final alphabet by using a StringBuilder. If there is any cycle in the graph i'm gonna return "". To check cycle i need to use a Map<Character, Boolean>.


time:O(n) where n is the length of all the words. we are going to run through it one time to init the adjacency list. We are going to run a second time to it to register all edges for each vertex with two pointer. After that i'm gonna run through all adjency element O(V+E) of our own graph, but from the input it's still O(n). Recursively in worst case i'm gonna to run through all the graph but still O(n). At the end I have to reverse the string from the Builder so it's O(n). O(n) +O(n) +O(n)=> O(n)


space: O(1) because we can only have English letter alphabet, even if it's Lower or Upper case doesn't it's still fix. We are going two store maximum 52 elements max in the two map, and in the Builder. And for the cursivity 52 call in the call stack so we can reduce it to O(1).

*/

private final static boolean VISITED = true;
private final static boolean DONE = false;


public String foreignDictionary(String[] words) {
	Map<Character, List<Character>> adjacency = this.initAdjacency(words);
	Map<Character, Boolean> visited = new HashMap<>();
	StringBuilder builder = new StringBuilder();
	
	if(!this.fillAdjacency(words, adjacency)) {
		return "";
	}

	for(Map.Entry<Character, List<Character>> element: adjacency.entrySet()) {
		char node = element.getKey();
		if(this.dfs(adjacency, visited, builder, node)) {
			return "";
		}
	}
	
	return builder.reverse().toString();

}


/*
[{h,(e)},{r,(n)}{n,(f)}{f,()}{e,(r)}]
                                ^
[{h,(DONE)}{e,(DONE)}{r,(DONE)}{n,(DONE)}{f,(DONE)}]
builder="fnreh"

hernf
*/


private boolean dfs(Map<Character, List<Character>> adjacency, Map<Character, Boolean> visited, StringBuilder builder, char node) {
	if(visited.containsKey(node)) {
		return visited.get(node);
	}

	visited.put(node, VISITED);

	for(char edge: adjacency.get(node)) {
		if(this.dfs(adjacency, visited, builder, edge)) {
			return VISITED;
		}
	}

	visited.put(node, DONE);

	builder.append(node);

	return DONE;


}


/*
"hrn","hrf","er","enn","rfnn"]
                   1     2
  0     1     2     3     4
[{h,(e)},{r,(n)}{n,(f)}{f,()}{e,(r)}]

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
"hrn","hrf","er","enn","rfnn"]
  ^ 

[{h,()},{r,()}{n,()}{f,()}{e,()}]

*/


private Map<Character, List<Character>> initAdjacency(String[] words) {
	Map<Character, List<Character>> adj = new HashMap<>();

	for(String word: words) {
		//tradeoff, more maintainable but more memory consuming
		for(char c : word.toCharArray()) {
			adj.putIfAbsent(c, new ArrayList<>());
		}
	}
	
	return adj;
}


}












