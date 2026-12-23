class Solution {


/*
I'm thinking of first creating the adjacency list. it's an undirect graph so two vertex are edges of each other. I'm gonna use a Map<Integer, List<Integer>>.
I'm going to run with a main loop through each nodes. And register the visited node in a Map<Integer, Boolean> visited. 
And from that each time i'm gonna check if the node has already been visited. With a counter i can return the number of graph.

time: O(V+E)where V is the number of Vertex and E the number Edges, we are running through each vertex and vertex's edges associated once.

space: O(V+E) we are going to store in a adjacency map all vertex and associated vertex. In addition we are going to have in the call stack V call corresponding of the length/height of the graph in worst case.

*/


/*

n = 5, edges = [[0,1],[1,2],[3,4]]


[{0,(1)}, {1,(0,2)},{2,(1)},{3,(4)},{4,(3)}]
  1
i=0



*/

private final static boolean VALIDE = true;
private final static boolean UNVALIDE = false;

public int countComponents(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacencyList(edges);
	Set<Integer> visited = new HashSet<>();
	int nbGraph = 0;

	for(int i = 0; i < n; i++) {
		if(this.dfs(adjacency, i, visited) == VALIDE) {
			nbGraph++;
		}
	}

	return nbGraph;
}

/*

[{0,(1)}, {1,(0,2)},{2,(1)},{3,(4)},{4,(3)}]
  1  2     1    2    3  
i=5
visited=[0,1,2,3,4,5]

*/


private boolean dfs(Map<Integer, List<Integer>> adjacency, int node, Set<Integer> visited) {
	if(visited.contains(node)) {
		return UNVALIDE;
	}
	visited.add(node);	

	if(!adjacency.containsKey(node)) {
		return VALIDE;
	}


	for(int edge : adjacency.get(node)) {
		this.dfs(adjacency, edge, visited);
	}
	
	return VALIDE;
}


/*

 [[0,1],[1,2],[3,4]]
               ^ 

[{0,(1)}, {1,(0,2)},{2,(1)},{3,(4)},{4,(3)}]

*/

private Map<Integer, List<Integer>> initAdjacencyList(int[][] edges) {
	Map<Integer, List<Integer>> adjacency = new HashMap<>();

	for(int[] edge: edges) {
		adjacency.putIfAbsent(edge[0], new ArrayList());
		adjacency.putIfAbsent(edge[1], new ArrayList());
		adjacency.get(edge[0]).add(edge[1]);
		adjacency.get(edge[1]).add(edge[0]);

	}

	return adjacency;
}


}