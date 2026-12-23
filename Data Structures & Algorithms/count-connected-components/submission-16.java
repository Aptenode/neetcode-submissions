class Solution {

//time: O(V + E) where V is the number of vertex and E the number edges/connection and so we are running through each node and edges 
//space: O(V) in worst case where we have only one component, we are going to have n call in the call stack, and we are using a set that can store all the node, and a map to store Relationship, adjency list


public int countComponents(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjency = this.initAdjencyList(edges);
	Set<Integer> path = new HashSet<>();
	int counter = 0;
	for(int i = 0; i < n; i++) {
		if(!path.contains(i)) {
			counter++;
			this.dfs(i, adjency, path);
		}
	}

	return counter;
}

/*
[[0,1],[1,2],[3,4]] n = 5
[0,(1)][1,(0,2)][2,(1)][3,(4)][4,(3)]
	0
       / 
      1
       \
        2


      3
     /
    4	
    
path:[0,1,2,3,4]

*/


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


	for(int[] edge: edges) {
		adjency.putIfAbsent(edge[0], new ArrayList<>());
		adjency.putIfAbsent(edge[1], new ArrayList<>());
		adjency.get(edge[0]).add(edge[1]);
		adjency.get(edge[1]).add(edge[0]);	
	}
	return adjency;
}

}
