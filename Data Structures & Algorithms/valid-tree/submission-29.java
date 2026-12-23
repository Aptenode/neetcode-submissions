class Solution {

/*
time: O(V+E)
space: O(V+E)


[0,1],[0,2],[0,3],[1,4]


*/

private final boolean VALIDE = true;
private final boolean INVALIDE = false;

public boolean validTree(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacency(edges);
	Set<Integer> visited = new HashSet<>();

	if(this.dfs(0, -1, adjacency, visited) == INVALIDE) {
		return INVALIDE;
	}	


	return visited.size() == n;
}

/*

[0,1],[0,2],[0,3],[1,4] n=5
[{0,(1,2,3)}{1,(0,4)}{2,(0)}{3,(0)}{4,(1)}
  1  2       2    3
visited=[0,1]


*/

private boolean dfs(int node, int previous, Map<Integer, List<Integer>> adjacency, Set<Integer> visited) {
	if(visited.contains(node)) {
		return INVALIDE;
	}

	visited.add(node);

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

	return VALIDE;

}

/*

[0,1],[0,2],[0,3],[1,4] n=1

[{0,(1,2,3)}{1,(0,4)}{2,(0)}{3,(0)}{4,(1)}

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
