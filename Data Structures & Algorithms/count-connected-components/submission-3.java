class Solution {


        //        0
        //       /
        //      1
        //       \
        //        2

        //      3
        //      |
	    //  4

//{[0, (1)], [1, (0,2)],  [2, (1)],  [3, (4)],  [4, (3)]}

//0 1 2 3 4
//      ^
//path[0,1,2]
//counter=1
public int countComponents(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjencies = initAdjenciesList(edges);
	Set<Integer> path = new HashSet<>();

	int counter = 0;
	
	for(int i = 0; i < n; i++) {
		if (!path.contains(i)) {
			counter++;
			this.dfs(adjencies,-1, path, i);
		}		
	}
	return counter;
}

private void dfs(Map<Integer, List<Integer>> adjencies, int prev, Set<Integer> path, int node) {
	if(path.contains(node)) {
		return;
	}

	path.add(node);

	if(!adjencies.containsKey(node)) {
		return;
	}

	for(int edge: adjencies.get(node)) {
		if(prev == edge) {
			continue;
		}
		this.dfs(adjencies, node, path, edge);
	}

}


//                0
//               /
//              1
//               \
//                2

//              3
//              |
// 	     4

// [[0,1],[1,2],[3,4]]
//         ^

// {[0, (1)], [1, (0,2)],  [2, (1)],  [3, (4)],  [4, (3)]}

private Map<Integer, List<Integer>> initAdjenciesList(int[][] edges) {
	Map<Integer, List<Integer>> adjencies = new HashMap<>();

	for(int[] edge: edges) {
		adjencies.putIfAbsent(edge[0], new ArrayList<>());
		adjencies.putIfAbsent(edge[1], new ArrayList<>());
		adjencies.get(edge[0]).add(edge[1]);
		adjencies.get(edge[1]).add(edge[0]);
	}
	return adjencies;
}

}