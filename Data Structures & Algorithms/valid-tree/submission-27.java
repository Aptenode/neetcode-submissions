class Solution {

/*

time: O(V+E)
space: O(V+E)

*/

private final boolean VALIDE = true;
private final boolean INVALIDE = false;

public boolean validTree(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacencyList(edges);
	Map<Integer, Boolean> visited = new HashMap<>();

	if(this.dfs(0, -1, adjacency, visited) == INVALIDE) {
		return INVALIDE;
	}

	return n == visited.size();	
}

/*
[0,1],[1,2],[2,3],[1,3],[1,4] n = 5

[{0,(1)}{1,(0,2,3,4)}{2,(1,3)}{3,(2,1)}{4,(1)}]
  1  2   2    3       3    4   4    5   
visited=[0-f,1-f,2-f,3-f,]

*/
private boolean dfs(int node, int previous, Map<Integer, List<Integer>> adjacency, Map<Integer, Boolean> visited) {
	if(visited.containsKey(node)) {
		return visited.get(node);
	}

	visited.put(node, INVALIDE);

	if(!adjacency.containsKey(node)) {
		return VALIDE;	
	}



	for(int edge: adjacency.get(node)) {
		if(edge == previous) {
			continue;
		}

		if(this.dfs(edge, node, adjacency, visited) == INVALIDE) {
			return INVALIDE;
		}
	}

	visited.put(node, VALIDE);
	return VALIDE;

}


/*
[0,1],[1,2],[2,3],[1,3],[1,4] n = 5

[{0,(1)}{1,(0,2,3,4)}{2,(1,3)}{3,(2,1)}{4,(1)}]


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
