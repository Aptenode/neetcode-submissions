class Solution {

/*

I'm thinking of using graph, with a map to register adjacency list. Use a Set<Integer> to register the run of a path. I have to think if each path i have a cycle in it. So i have to use back tracking to not pollutate the register node cross from one path to another.


               0
             /   \
            1     2
           /
          2
             

               0
             /   \
            1     2
           / \
          2   0
             

time: O(V+E) where V is the number of vertex and E the number of edges, i'm gonna run through each path of the graph and so run through each node and node's edges.


space: O(V+E) i'm gonna store all the nodes, and node's eage in a map. In addition we are going to have in worst case V calls in the call stack and V node in the Set.

*/




public boolean canFinish(int numCourses, int[][] prerequisites) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacency(prerequisites);
	Set<Integer> path = new HashSet<>();

	for(int i = 0; i < numCourses; i++) {
		if(!this.dfs(adjacency, path, i)) {
			return false;
		}
	}

	return true;
}

/*
n=3

0 1 2
^

[{0,(1,2)},{1,(2)}]
  1  2     3

path=[0,1]

*/

private boolean dfs(Map<Integer, List<Integer>> adjacency, Set<Integer> path, int node) {
	if(path.contains(node)) {
		return false;
	}

	if(!adjacency.containsKey(node)) {
		return true;
	}

	path.add(node);
	
	for(int edge: adjacency.get(node)) {
		if(!this.dfs(adjacency, path, edge)) {
			return false;
		}
	}

	adjacency.put(node, new ArrayList<>());
	path.remove(node);
	

	return true;

}

/*
n=2

[0,1][0,2][1,0]
 ^
[{0,(1,2)},{1,(0)}]

*/

private Map<Integer, List<Integer>> initAdjacency(int[][] edges) {

	Map<Integer, List<Integer>> adjacency = new HashMap<>();

	for(int[] edge: edges) {
		adjacency.putIfAbsent(edge[0], new ArrayList<>());
		adjacency.get(edge[0]).add(edge[1]);
	}

	return adjacency;
}


}












