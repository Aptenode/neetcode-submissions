
class Solution {




//n = 5, edges = [[0,1],[1,2],[3,4]]

//{0,(1), 1,(0,2), 2,(1) 3,(4) 4,(3)}
//path=01
//i=0
//time:O(V + E), where V is the number of vertex, and E the number of Edge, in worst case, if we have one component, whe construct the map with O(V + E) and we run though each node and each edges so O(V + E) + O(V + E) => O(V + E)
//space: O(V + E) we store in worst case each node and edges in the map, furthermore we have in the call stack the longest path so the longest component (in terme of node) in the call stack
public int countComponents(int n, int[][] edges) {
	int counter = 0;
	Map<Integer, List<Integer>> adjency = this.initAdjencyList(edges);
	Set<Integer> path = new HashSet<>();

	for(int i = 0; i < n; i++) {
		if(!path.contains(i)) {
			counter++;
			this.dfs(i, adjency, path);
		}
	}	
	return counter;
}



private void dfs(int node, Map<Integer, List<Integer>> adjency, Set<Integer> path) {
	if(path.contains(node)) {
		return;
	}
	path.add(node);

	if(!adjency.containsKey(node)) {
		return;
	}

	for(int edge: adjency.get(node)) {
		this.dfs(edge, adjency, path);
	}
}

private Map<Integer, List<Integer>> initAdjencyList(int[][] edges) {
	Map<Integer, List<Integer>> adjency = new HashMap<>();

	for(int[] edge : edges) {
		adjency.putIfAbsent(edge[0], new ArrayList<>());
		adjency.putIfAbsent(edge[1], new ArrayList<>());
		adjency.get(edge[0]).add(edge[1]);
		adjency.get(edge[1]).add(edge[0]);
	}
	return adjency;
}


}