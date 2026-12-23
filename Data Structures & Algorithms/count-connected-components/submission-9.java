class Solution {
public int countComponents(int n, int[][] edges) {
	int counter = 0;
	Map<Integer, List<Integer>> adjencies = this.initAdjencyList(edges);
	Set<Integer> path = new HashSet<>();

	for(int i = 0; i < n; i++) {
		if(!path.contains(i)) {
            this.dfs(adjencies, path, -1, i);
			counter++;
		}
	}
	return counter;
}

//n = 5, edges = [[0,1],[1,2],[3,4]]
//{0, (1,2)}{1, (0,2)}{2, (0,1)}{3, (4)}{4, (3)}
//
//path=0,1
//i=0
//counter=0

private void dfs(Map<Integer, List<Integer>> adjencies, Set<Integer> path , int prev, int node) {
	if(path.contains(node) || !adjencies.containsKey(node)) {
		return;
	}
	
	path.add(node);

	for(int edge: adjencies.get(node)) {
		this.dfs(adjencies, path, node, edge);
	}
}


private Map<Integer, List<Integer>>  initAdjencyList(int[][] edges) {
	Map<Integer, List<Integer>> adjencies = new HashMap<>();


	for(int[] edge: edges) {
		adjencies.putIfAbsent(edge[0], new ArrayList());
		adjencies.putIfAbsent(edge[1], new ArrayList());
		adjencies.get(edge[0]).add(edge[1]);
		adjencies.get(edge[1]).add(edge[0]);
	}


	return adjencies;
}



}