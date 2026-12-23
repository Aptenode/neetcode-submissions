class Solution {

/*

I'm thinking of graph. first i'm gonna have to create the adjacency list with a Map<Integer, List<Integer>>, after that i'm gonna run with a main loop to start from each node, vertex. With a Map<Integer, Boolean> i'm going to register the visited node. And so with a counter, i'm gonna counter only the new component.


time: O(V+E) where V is the number of vertex and E the number of edges. So I'm gonna run through each vertex and edge once.
space: O(V+E) we are going to store in an adjacency list all vertex and vertex' edges, In addition we are recursively run through all graph and in worst case have the height of the graph as call in the callstack. In addition too we are going to store V element in the Map of visited node. So O(V+E) + O(V) + O(V) => O(V+E)


*/


/*
n = 5, edges = [[0,1],[1,2],[3,4]]
                             ^

i=0
[{0,(1)},{1,(0,2)},{2,(1)},{3,(4)},{4,(3)}]

[]
*/

public int countComponents(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacency(edges);
	Set<Integer> visited = new HashSet<>();
	int counter = 0;

	for(int i = 0; i < n; i++) {
		if(this.dfs(i, adjacency, visited)) {
			counter++;
		}
	}

	return counter;
}

/*
n = 6, edges = [[0,1],[1,2],[3,4]]
                             ^

i=3
[{0,(1)},{1,(0,2)},{2,(1)},{3,(4)},{4,(3)}]
  1  2    3    4    5
[0,1,2,3,4,5]
*/


private boolean dfs(int node, Map<Integer, List<Integer>> adjacency, Set<Integer> visited) {
	if(visited.contains(node)) {
		return false;
	}

	visited.add(node);

	if(!adjacency.containsKey(node)) {
		return true;
	}


	for(int edge: adjacency.get(node)) {
		this.dfs(edge, adjacency, visited);
	}

	return true;
}

/*
n = 5, edges = [[0,1],[1,2],[3,4]]
                             ^

[{0,(1)},{1,(0,2)},{2,(1)},{3,(4)},{4,(3)}]

*/

private Map<Integer, List<Integer>> initAdjacency(int[][] edges) {
	Map<Integer, List<Integer>> adjacency = new HashMap<>();

	for(int[] edge: edges) {
		adjacency.putIfAbsent(edge[0], new ArrayList<>());
		adjacency.putIfAbsent(edge[1], new ArrayList<>());
		adjacency.get(edge[0]).add(edge[1]);
		adjacency.get(edge[1]).add(edge[0]);
	}

	return adjacency;
}
}
