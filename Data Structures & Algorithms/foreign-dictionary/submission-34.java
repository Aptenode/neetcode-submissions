class Solution {


/*

time: O(L + ) where L is the length of all the words from the input, I'm going to run again through all the words and potentially all the letter one more time so it's O(2L), After i'm running through m'y adjency list, and create run through each V and V'Eges so it's going to be V + E, so it's O(2L+V+E), and at the end I have to reverse my string constructed, and length of my string is the number of node V, so at the end it's O(2L+2V+E) => O(L+V+E)


space: O(V + E) i'm storing the adjency list in a map so all V vertex with their associated E edges. recursilvely i'm going to have in call stack  the height of graphe and so O(V). And i'm storing a string Builder of the the size of V, so  O(3V + E) =>  O(V + E)



*/



/*
 ["hrn","hrf","er","enn","rfnn"]
[{h,(e)}{r,(n)}{n,(f)}{f,()}{e,(r)}]
   ^

*/

public String foreignDictionary(String[] words) {
	StringBuilder result = new StringBuilder();
	Map<Character, List<Character>> adjency = this.initAdjencyList(words);
	Map<Character, Boolean> path = new HashMap<>();

	if(!this.fillAdjencyList(words, adjency)) {
		return "";
	}


	for(Character node: adjency.keySet()) {
		if(this.dfs(node, adjency, path, result)) {
			return "";
		}
	}

	
	return result.reverse().toString();
}

/*
adj[{h,(e)}{r,(n)}{n,(f)}{f,()}{e,(r)},{a}]
	1      3      4    5       2
node=
path[{h,(true)}, {e,(true)}, {r,(false)}, {n,(true), {n,(false)}, {f,(false)]
res=fnreh => hernf
	


*/

private boolean dfs(char node, Map<Character, List<Character>> adjency, Map<Character, Boolean> path, StringBuilder result) {
	if(path.containsKey(node)) {
		return path.get(node);
	}

	path.put(node, true);

	for(char edge : adjency.get(node)) {
		if(this.dfs(edge, adjency, path, result)) {
			return true;
		}
	}
		
	path.put(node, false);
	result.append(node);
    return false;
}



/*
 ["hrn","hrf","er","enn","rfnn"]
                    ^
w1=rfn|n
   ^ 
w2=rfn
   ^
minLength=3
[{h,(e)}{r,(n)}{n,(f)}{f,()}{e,(r)}]

*/

private boolean fillAdjencyList(String[] words, Map<Character, List<Character>> adjency) {

	for(int i = 0; i < words.length; i++) {
		if(i + 1 >= words.length) {
			break;
		} 
		String word1 = words[i];
		String word2 = words[i + 1];
		int minLength = Math.min(word1.length(), word2.length());

		if(word1.length() > word2.length() && word1.substring(0, minLength).equals(word2)) {
			return false;
		}
		
		for(int j = 0; j < minLength; j++) {
			char c1 = word1.charAt(j);
			char c2 = word2.charAt(j);
			if(c1 != c2) {
				adjency.get(c1).add(c2);
				break;
			}		
		}

	}	

	return true;
}

/*
 ["hrn","hrf","er","enn","rfnn"]
[{h,()}{r,()}{n,()}{f,()}{e,()}]

*/

private Map<Character, List<Character>> initAdjencyList(String[] words) {
	Map<Character, List<Character>> adjency = new HashMap<>();

	for(String word: words) {
		//tradeoff space usage instead of using .charAt() with index, but it is more maintainable
		for(char c: word.toCharArray()) {
			adjency.putIfAbsent(c, new ArrayList<>());
		}
	}

    return adjency;
}

}



