class Solution {


/*

I'm thinking of graph and so create the adjacency list, based on Map<Integer,List<Integer>>, with a Set<Integer> i'm just going to register all visited node. I'm gonna recursively register all visited node by running through the graph. I'm going to have a main loop to be able to run from 0 to n. And each time i'm running the dfs if there is unvisited graph i'm gonna add + 1 to a counter 


time: O(V+E) where V is the number of Vertex and E the number of edge, I'm going to run through each vertex and all adjacent edges once.
space: O(V+E) i'm going to store all the Vertex and Edges in an adjacency list. We have in addition a set that is going to have O(V) space, and in worst case we are going to have O(V) call in the call stack.

*/



public int countComponents(int n, int[][] edges) {
	Map<Integer,List<Integer>> adjacency = this.initAdjacencyList(edges);
	Set<Integer> visited = new HashSet<>();

	int counter = 0;

	for(int i = 0; i < n; i++) {
		if(this.dfs(adjacency, visited, i)) {
			counter++;
		}
	}

	return counter;
}

/*
[[0,1],[1,2],[0,2],[3,4]]

{0,(1,2)}{1,(0,2)}{2,(1,0)}{3,(4)}{4,(3)}

*/

/*
n = 5, edges = [[0,1],[1,2],[3,4]]

0 1 2 3 4
^

{0,(1,2)}{1,(0,2)}{2,(1,0)}{3,(4)}{4,(3)}
 1  2     3    4   5  6
node=0
visited=[0,1,2]
counter=1
*/

private boolean dfs(Map<Integer,List<Integer>> adjacency, Set<Integer> visited, int node) {
	if(visited.contains(node)) {
		return false;
	}

	visited.add(node);

	if(!adjacency.containsKey(node)) {
		return true;
	}

	for(int edge: adjacency.get(node)) {
		this.dfs(adjacency, visited, edge);
	}

	return true;
}

/*
edges = [[0,1],[1,2],[3,4]]
                      ^
[{0,(1)}, {1,(0,2)},{2,(1)},{3,(4)},{4,(3)}]

*/

private Map<Integer,List<Integer>> initAdjacencyList(int[][] edges) {
	Map<Integer,List<Integer>> adjacency = new HashMap<>();

	for(int[] edge: edges) {
		adjacency.putIfAbsent(edge[0], new ArrayList<>());
		adjacency.putIfAbsent(edge[1], new ArrayList<>());
		adjacency.get(edge[0]).add(edge[1]);
		adjacency.get(edge[1]).add(edge[0]);
	
	}

	return adjacency;
}


}






