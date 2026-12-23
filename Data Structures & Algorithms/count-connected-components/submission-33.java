class Solution {

/*
I'm thinking of using graph, with a Map<Integer, List<Integer>> to register all the V and V's edges. I'm gonna use a Set to know how many node we cross. And so with a main loop, i'm gonna run through n nodes, for each run, i'm gonna register all cross node in a Set. At the begining of the recursivity i'm gonna stop the process if I already meet the node, and so with a counter we are going to be able to count the number of component met.


time: O(V + E), where V is the number of Vertex and E the number of edges, I'm gonna run through all the vertex and edges once.
space: O(V + E) we are going to store all the Vertex, and Vertex edge's in a MAp. In addition we are going to store V element in the path in worst case, and so also have V number of call in the call stack. But it remain O(V + E);

*/



/*
n=5
[0,1],[1,2],[3,4]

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

n=5

0  1  2  3  4
         ^

[{0,(1)},{1,(0,2)},{2,(1)},{3,(4)},{4,(3)}]
  1  2    3    4    5     
visited=[0,1,2,3,]
counter=0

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
n=5
[0,1],[1,2],[3,4]
            ^
[{0,(1)},{1,(0,2)},{2,1},{3,4},{4,3}]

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
