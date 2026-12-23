class Solution {



/*
                    0
                 / | |
                1  2 3
                |
                4

                0
                |
                1
              / | \
             2  3  4
             |
             3

 time: O(V + E), where V is the number of vertex, and E the number of edges/connections and so i'm going to create the adjency list O(V + E)
and i'm going to run through each node and each edges to check if there is any edges pointing to the same nodes. So O(V + E) + O(V + E) = > O(V + E)
space: O(V + E), in worst cas we are going to recursively have in the call stack the heigh of the tree so V. But we are storing all nodes and their connection in a map so it's going to be O(V) + O(V + E) => O(V + E);

*/
/*

adj[{0,(1)},{1,(0,2,3,4)},{2,(1,3)},{3,(1,2)}{4,(1)}]
path[]
*/

public boolean validTree(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjency = this.initAdjencyList(edges);
	Set<Integer> path = new HashSet<>();

	if(!this.dfs(0, -1, adjency, path)) {
		return false;
	}

	return n == path.size();
}


/*

                0
                |
                1
              / | \
             2  3  4
             |
             3

adj[{0,(1)},{1,(0,2,3,4)},{2,(1,3)},{3,(1,2)}{4,(1)}]
     1            2             3       4
path[0,1,2,3]
node=3
pre =2
*/

private boolean dfs(int node, int previousNode, Map<Integer, List<Integer>> adjency, Set<Integer> path) {
	if(path.contains(node)) {
		return false;
	}
	
	path.add(node);

    if(!adjency.containsKey(node)) {
        return true;
    }


	for(int edge: adjency.get(node)) {
		if(edge == previousNode) {
			continue;
		} 
		if(!this.dfs(edge, node, adjency, path)) {
			return false;
		}
	}


	return true;
}

/*

[[0, 1], [1, 2], [2, 3], [1, 3], [1, 4]]
          ^
[{0,(1)},{1,(0,2,3,4)},{2,(1)},{3,(1)}{4,(1)}]

*/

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
