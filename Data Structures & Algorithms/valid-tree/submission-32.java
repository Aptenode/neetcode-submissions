class Solution {

/*     
    time: O(V+E)
    space: O(V+E)

    n=0

         0
        

[0,1],[0,2],[0,3],[1,4]
[{0(1,2,3)}, {1(0,4)}, {2(0)}, {3(0)}, {4(1)}]
  1     2   
path=[{0, VALIDE}{1, VALIDE}{4, VALIDE}{2, VALIDE}{3, VALIDE}]

*/

private final boolean VALIDE = true;
private final boolean INVALIDE = false;


public boolean validTree(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjacency = initAdjacency(edges);
	Map<Integer, Boolean> path = new HashMap<>();

	if(dfs(0, -1, adjacency, path) == INVALIDE) {
		return INVALIDE;
	}

	return n == path.size();
		
}

private boolean dfs(int node, int prev, Map<Integer, List<Integer>> adjacency, Map<Integer, Boolean> path) {
	if(path.containsKey(node)) {
		return path.get(node);
	}

	path.put(node, INVALIDE);
	
	if(!adjacency.containsKey(node)) {
		return VALIDE;
	}

	for(int edge: adjacency.get(node)) {
		if(edge == prev) {
			continue;
		}
		if(dfs(edge, node, adjacency, path) == INVALIDE) {
			return INVALIDE;
		}
	}	

	path.put(node, VALIDE);
	return VALIDE;
}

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
