class Solution {

/*
I'm thinking of graph, and using adjacency list. First i'm gonna init the adjacency list with key all the letter, 
After that from the input, i'm gonna fill the adjacency list with the weight of each letter, by running through the list of words. With and index and index + 1 i'm comparing two words at the same time and at the first difference in terme of char i'm gonna register in the adjacency list the diff. for each lap i have to check one diff. if word1 has the same prefix and is longest that word2 i'm gonna return "";

After filling the Map<Character, List<Character>>, i'm gonna create the alphabet with DFS way.
I'm gonna use another Map<Character, Boolean> to follow the node already visited. If there is any cycle, i'm gonna return "";
Using a builder, i'm gonna add each char at the end of the recursion, and so register in reverse order, i gonna reverse the string before return it.


time: O(n), where n is the number of char of all the string. I'm gonna run through it two time.
space: O(n), i'm gonna store all the letter in the adjacency list, so in worst case it's going to be n letters, I'm going to use path, that is a map storing in worst case n element. In worst case where the graph is looking to a linked list, i'm going to have n element, so call in the call stack.


*/

private final static boolean VISITED = true;
private final static boolean DONE = false;

/*

["hrn","hrf","er","enn","rfnn"]
                      1     2
   0     1    2    3      4 

  
[{h,(e)},{r,(n)},{n,(f)},{f,()},{e,(r)}]
   ^

*/

public String foreignDictionary(String[] words) {
    Map<Character, Boolean> path = new HashMap<>();
	StringBuilder builder = new StringBuilder();
	Map<Character, List<Character>> adjacency = this.initAdjacencyList(words);
	
	if(!this.fillAdjacencyList(words, adjacency)) {
		return "";
	}

	for(Map.Entry<Character, List<Character>> element: adjacency.entrySet()) {
		char node = element.getKey();
		if(this.dfs(node, adjacency, path, builder)) {
			return "";
		}		
	}
   	
	return builder.reverse().toString();
}

/*

  
[{h,(e)},{r,(n)},{n,(f)},{f,()},{e,(r)}]
  1  

[{h,DONE},{e,DONE},{r,DONE},{n,DONE},{f,DONE}]
builder="fnreh"
hernf
*/


private boolean dfs(char node, Map<Character, List<Character>> adjacency, Map<Character, Boolean> path, StringBuilder builder){
	if(path.containsKey(node)) {
		return path.get(node);
	}

	path.put(node, VISITED);


	for(char edge: adjacency.get(node)) {
		if(this.dfs(edge, adjacency, path, builder)) {
			return VISITED;
		}
	}
	
	path.put(node, DONE);
	builder.append(node);
    return DONE;
}


/*

["hrn","hrf","er","enn","rfnn"]
                      1     2
   0     1    2    3      4 

  
[{h,(e)},{r,(n)},{n,(f)},{f,()},{e,(r)}]

*/


private boolean fillAdjacencyList(String[] words, Map<Character, List<Character>> adjacency) {
	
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
[{h,()},{r,()},{n,()},{f,()},{e,()}]
*/


private Map<Character, List<Character>> initAdjacencyList(String[] words) {
	Map<Character, List<Character>> adjacency = new HashMap<>();

	for(String word: words) {
		//tradeoff instead of using charAt and pointer, easy to read and maintain. but more memory consuming
		for(char c : word.toCharArray()) {
			adjacency.putIfAbsent(c, new ArrayList<>());
		}
	}
    return adjacency;
}

}


















