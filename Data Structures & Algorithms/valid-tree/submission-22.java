class Solution {

/*
 


        0
       / 
      1
    / | \
   2  4  3
  /
 3
I'm thinking creating an adjency list to generate the graphe. With a dfs function, i'm going to run through each node, so for each vertex i'm going to run through each other edges. I'm going to register each node visited with a Set.
If two time i cross a node i'm going to return false, else if i'm gonna returne true. The trick is to recursively run through the tree. But to pass the previous value, so the parent to avoid running through it again. at the end we have to be sure that our Set has the of the node, meaning we don't have two tree.

time: O(V + E) where V is the number of vertex and edges the number of edges. So we are going to run through each node and for each node we are going to run through it.
space: O(V + E) we are going to store all the vertex and edges in the HashMap, in addition we are going to store all the visited node in a Set so O(V), and we are in worst case to have in the stack V corresponding of the number of node if in worst case that look like a linked list, but  O(V + E) + O(V) +  O(V) =>  O(V + E) 

*/


public boolean validTree(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacencyList(edges);
	Set<Integer> path = new HashSet<>();

	if(!this.dfs(0, -1, adjacency, path)) {
		return false;
	}

	return path.size() == n;
}



/*

[[0, 1], [1, 2], [2, 3], [1, 3], [1, 4]]
                            ^
[{0,(1)},{1,(0,2,3,4)}{2,(1,3)}{3,(2,1)}{4,(1)}]
  1  2    3    4       5    6
prev=2
node=3
path[0,1,2,3]

*/

private boolean dfs(int node, int previous, Map<Integer, List<Integer>> adjacency, Set<Integer> path ) {
	if(path.contains(node)) {
		return false;
	}
	path.add(node);

	//todo : check the possibilities
	if(!adjacency.containsKey(node)) {
		return true;
	}


	for(int edge: adjacency.get(node)) {
		if(edge == previous) {
			continue;
		}

		if(!this.dfs(edge, node, adjacency, path)) {
			return false;
		}
	}

	return true;
}

/*

[[0, 1], [1, 2], [2, 3], [1, 3], [1, 4]]
                            ^
[{0,(1)},{1,(0,2,3,4)}{2,(1,3)}{3,(2,1)}{4,(1)}]


*/


private Map<Integer, List<Integer>> initAdjacencyList(int[][] edges) {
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


















