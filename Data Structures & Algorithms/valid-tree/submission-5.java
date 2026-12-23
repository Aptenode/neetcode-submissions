class Solution {
public boolean validTree(int n, int[][] edges) {
	Map<Integer, List<Integer>> nodeEdges = this.initEdges(edges);
	Set<Integer> path = new HashSet<>();

	if (!this.dfs(nodeEdges, path, -1, 0)) {
		return false;
	}


	return path.size() == n;
}

private boolean dfs(Map<Integer, List<Integer>> nodeEdges, Set<Integer> path, int previous, int node) {
	if(path.contains(node)) {
		return false;
	}
	
	path.add(node);

    if(!nodeEdges.containsKey(node)) {
        return true;
    }

	for(int edge : nodeEdges.get(node)) {
		if(edge == previous) {
			continue;
		}
		if(!this.dfs(nodeEdges, path, node, edge)) {
			return false;
		}
		
	}


	return true;
}



private Map<Integer, List<Integer>> initEdges(int[][] edges) {
	Map<Integer, List<Integer>> nodeEdges = new HashMap<>();

	for(int[] edge: edges) {
		nodeEdges.putIfAbsent(edge[0], new ArrayList<>());
		nodeEdges.putIfAbsent(edge[1], new ArrayList<>());
		nodeEdges.get(edge[0]).add(edge[1]);
		nodeEdges.get(edge[1]).add(edge[0]);
	}


	return nodeEdges;
}






}

//       0
//     / | \
//    1  2  3
//    |
//    4


//          0
//        / 
//       1 
//      /|\
//     2 3 4
//     |
//     3