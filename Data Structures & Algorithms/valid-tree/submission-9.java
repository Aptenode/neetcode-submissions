class Solution {
public boolean validTree(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjency = this.initAdjencyList(edges);
	Set<Integer> path = new HashSet<>();

    if(!this.dfs(adjency, path, -1, 0)) {
        return false;
    }

	return n == path.size();
}

        //        0
        //       /
        //      1 
        //    / | \  
        //   4  2  3 

//[{0, (1)}, {1, (0,2,3,4)}, {2, (1,3)}, {3, (1)}, {4, (1)}]
//path(0,1,2,3)
//prev=1 //node=2

private boolean dfs(Map<Integer, List<Integer>> adjency, Set<Integer> path, int previousNode, int node ) {
	if (path.contains(node)) {
		return false;
	}
	
	path.add(node);

	if(!adjency.containsKey(node)) {
		return true;
	}	

	for(int edge : adjency.get(node)) {
		if(edge == previousNode) {
			continue;
		}
		if(!dfs(adjency, path, node, edge)) {
			return false;
		} 
	}
	
	adjency.put(node, new ArrayList());
	return true;


}

        //        0
        //       /
        //      1 
        //    / | \  
        //   4  2  3 

//[{0, (1)}, {1, (0,2,3,4)}, {2, (1,3)}, {3, (1)}, {4, (1)}]



private Map<Integer, List<Integer>> initAdjencyList(int[][] edges) {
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



