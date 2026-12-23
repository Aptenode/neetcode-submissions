class Solution {

/*     
    time: O(V+E)
    space: O(V+E)


[0,1],[1,2],[3,4]
 ^

set=[0,1,2,]

adj=[{0,(1)}{1,(0,2)},{2,(1)}{3,(4)}{4,(3)}]
      1      2         3    

*/

public int countComponents(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjacency = initAdjacency(edges);
	Set<Integer> visited = new HashSet<>();
	int counter=0;

	for(int i = 0; i < n; i++) {
		if(!visited.contains(i)) {
			counter++;
			dfs(i, adjacency, visited);
		}
	}

	return counter;
}

/*

node=4
counter=1
set=[0,1,2,3,4]

adj=[{0,(1)}{1,(0,2)},{2,(1)}{3,(4)}{4,(3)}]
                              1      2 

*/

private void dfs(int node, Map<Integer, List<Integer>> adjacency, Set<Integer> visited) {
	if(visited.contains(node)) {
		return;
	}

	visited.add(node);

	if(!adjacency.containsKey(node)) {
		return;
	}

	for(int edge: adjacency.get(node)) {
		dfs(edge, adjacency, visited);
	}
}


/*
[0,1],[1,2],[3,4]
             ^

adj=[{0,(1)}{1,(0,2)},{2,(1)}{3,(4)}{4,(3)}]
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
