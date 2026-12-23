class Solution {

/*
time: O(V+E)
space: O(V+E)


n = 5, edges = [[0,1],[1,2],[2,3],[1,3],[1,4]]

[{0,(1)}, {1(0,2,3,4)}, {2(1,3)}{3(1,2)}{4,(1)} ]

0  1  2  3  4 
   ^

path=[0,1,4,2,3]




*/

private final boolean VALIDE = true;
private final boolean INVALIDE = false;

public boolean validTree(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacency(edges);
	Map<Integer, Boolean> visited = new HashMap<>();

	if(this.dfs(0, -1, adjacency, visited) == INVALIDE) {
			return false;
		}

	return visited.size() == n;
}


/*

n = 5, edges = [[0,1],[1,2],[2,3],[1,3],[1,4]]

[{0,(1)}, {1(0,2,3,4)}, {2(1,3)}{3(1,2)}{4,(1)} ]
  1  2     2   3         3   4   4 5
0  1  2  3  4 
   ^

visited=[{0, INVALIDE}, {1, INVALIDE} {2, INVALIDE} {3, INVALIDE}]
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
edges = [[0,1],[1,2],[2,3],[1,3],[1,4]]

[{0,(1)}, {1(0,2,3,4)}, {2(1,3)}{3(1,2)}{4,(1)} ]



*/

private Map<Integer, List<Integer>> initAdjacency(int[][] edges) {
	Map<Integer, List<Integer>> adjacency = new HashMap<>();

	for(int[] edge : edges) {
		adjacency.putIfAbsent(edge[0], new ArrayList<>());
		adjacency.putIfAbsent(edge[1], new ArrayList<>());
		adjacency.get(edge[0]).add(edge[1]);
		adjacency.get(edge[1]).add(edge[0]);
	}

	return adjacency;
}
}
