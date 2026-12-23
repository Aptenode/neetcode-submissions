class Solution {
public boolean validTree(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjency = initAdjency(edges);
	Set<Integer> path = new HashSet<>();

	if (!this.dfs(-1, 0, adjency, path)) {
		return false;
	}
	
	return path.size() == n;
}


            //          0
		    // /
            //        1
            //      / | \
            //     2  3  4
            //     |
            //     (3)   


     		//      0
		    // /
            //        1
            //      / | \
            //     2  3  4

// [[0, 1], [1, 2], [1, 3], [1, 4]]

//{0, (1)}{1, (0,2,3,4)}{2, (1)}{3, (1)}{4, (1)}
//  1       2             3         4
//path=0

private boolean dfs(int prev, int node, Map<Integer, List<Integer>> adjency, Set<Integer> path) {
	if(path.contains(node)) {
		return false;
	}

	path.add(node);
	
    if(!adjency.containsKey(node)) {
        return true;
    }

	for(int edge: adjency.get(node)) {
		if(edge == prev) {
			continue;
		} 
		if(!this.dfs(node, edge, adjency, path)) {
			return false;
		}
	}

	return true;
}



private Map<Integer, List<Integer>> initAdjency(int[][] edges) {
	Map<Integer, List<Integer>> adjency = new HashMap<>();

	for(int[] edge: edges) {
		adjency.putIfAbsent(edge[0], new ArrayList<>());
		adjency.putIfAbsent(edge[1], new ArrayList<>());
		adjency.get(edge[0]).add(edge[1]);
		adjency.get(edge[1]).add(edge[0]);
	}

	return adjency;
}


}



                    
