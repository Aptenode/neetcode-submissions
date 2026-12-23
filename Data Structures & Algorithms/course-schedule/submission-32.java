class Solution {

/*

I'm thinking of using graph and we have to find cycles. So in fact we have to check if the input is a DAG.
So first, i'm going to create the adjacency list of each vertex and its nodes/edges. 
After that i'm gonna run through all courses with a main loop starting 0 until it each numCourses.
I'm thinking of using a Map<Integer, Integer>, to track all visited courses. With this path we are able to know if during a path we alreagy cross a course once. or if we already cross the course during another path.
At the end we have to check if we meet all the courses by comparing the path with numCourses.


time: O(V+E) where V is the number of Vertex and E the number of Edges, we are going to run once on each node and node's edges
space: O(V) if the graph look like a linked list, we are going to have in call stack the heigh of the tree so all the nodes, as nb call.


 [[0,1],[1,2],[2,3]]



0 -> 1 -> 2 -> 3
^



*/


private final static boolean VALIDE = true;
private final static boolean INVALIDE = false;

public boolean canFinish(int numCourses, int[][] prerequisites) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacencyList(prerequisites);
	Map<Integer, Boolean> path = new HashMap<>();
	
	for(int i = 0; i < numCourses; i++) {
		if(this.dfs(i, adjacency, path) == INVALIDE) {
			return INVALIDE;
		}
	}
	return VALIDE; 
}

/*

  [[0,1],[1,0],[2,3]] numcourses=4

path [{0, (t)},{1, (t)},{2, (t)} {3, (null)}]
adj  [{0, (1)}, {1, (2)}, {2, (3)}]
       1   2     3   4     5   6

0 -> 1 -> 2 -> 3
          ^

*/


private boolean dfs(int node, Map<Integer, List<Integer>> adjacency, Map<Integer, Boolean> path) {
	if(path.containsKey(node)) {
		return path.get(node);
	}

	if(!adjacency.containsKey(node)) {
		return VALIDE;
	}

	path.put(node, INVALIDE);

	for(int edge : adjacency.get(node)) {
		if(this.dfs(edge, adjacency, path) == INVALIDE) {
			return INVALIDE;
		}
	}

	path.put(node, VALIDE);
	return VALIDE;

}


/*

 [[0,1],[1,2],[2,3]] numcourses=4
         ^
[{0, (1)}, {1, (2)}, {2, (3)}]

0 -> 1 -> 2 -> 3
^

*/
private Map<Integer, List<Integer>> initAdjacencyList(int[][] prerequisites) {
	Map<Integer, List<Integer>> adjacency = new HashMap<>();

	for(int[] edge: prerequisites) {
		adjacency.putIfAbsent(edge[0], new ArrayList());
		adjacency.get(edge[0]).add(edge[1]);

	}

	return adjacency;
}

}




















