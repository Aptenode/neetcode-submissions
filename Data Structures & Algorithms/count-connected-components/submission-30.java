class Solution {

/*

I'm thinking of running through the graph, and count how many component do we have. So from the input i have to construct the way to run through my graph and so to do that i need to use a Map<Integer, List<Integer>> to register the vertex and verstice's edges. With a Set<Integer> i'm going able to know which node has been visited so far. And with a loop and counter i'm gonna run through each node and se if it has been visited or not and at the know the number of component.

time: O(V + E), where V is the number of vertex and E the number of edges, i'm gonna run through each vertex and associated/adjacent edges.

space: O(V + E), we are going to store all the vertex and the adjacent edges in a map. In addition we are going to run in worst case, recursively to all vertex and so get the number of vertex as call in the call stack so O(V). In addition too, we are going to store all the Vertex in the path so O(V). O(V+E) + O(V) + O(V) => O(V+E)


*/



public int countComponents(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacency(edges);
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

0 <-> 1 <-> 2
 
3<->4

n 5
0 1 2 3 4
        ^


[{0,(1)}, {1,(0,2)}{2,(1)}{3,(4)}{4,(3)}]
         
visited=[0,1,2,3,4]

counter=1
*/

private boolean dfs(Map<Integer, List<Integer>> adjacency, Set<Integer> visited, int node) {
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

0 <-> 1 <-> 2
 
3<->4

[[0,1],[1,2],[3,4]]
               ^
[{0,(1)}, {1,(0,2)}{2,(1)}{3,(4)}{4,(3)}]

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
