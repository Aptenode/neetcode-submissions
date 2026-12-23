class Solution {

/*

I'm thinking of Graph, and so using dfs, with back tracking. I'm going to run through each path and try to find a cycle. Each time i finish the path i'm gonna back track the visited values, that i store. If during the run through the path i meet to time the same course, i'm going to find a cycle and so return false.
First i'm going to store the Relationship of courses, in an adjacency list, that is going to be a map, and that from it that I'm going to start.

time: O(V + E), where V is the number of vertex, and E the number of edges, i'm going for each vertex to run through all the edges
space: O(V), i'm going to use a Set to store all the visited Vertex for a path, in worst case i'm gonna store all the vertex in it if that look like a linked list. In addition in worst case i'm going to have V the number of vertex in terme of call in the call stack.


*/


/*

[[0,1],[0,2],[1,2]]

numCourses=3

0 1 2 3
^
[{0,(1,2)},{1,(2)}]
path=[]

*/

public boolean canFinish(int numCourses, int[][] prerequisites) {
	Map<Integer, List<Integer>> adjacency = this.initAdjacencyList(prerequisites);

	Set<Integer> path = new HashSet<>();


	for(int i = 0; i < numCourses; i++) {

		if(!this.dfs(i, adjacency, path)) {
			return false;
		}
	}	

    	return true;
}

/*


0 1 2 3
^
node=0
[{0,()},{1,()}]
  1
path=[]

*/

private boolean dfs(int node, Map<Integer, List<Integer>> adjacency, Set<Integer> path) {
	if(path.contains(node)) {
		return false;
	}

	if(!adjacency.containsKey(node)) {
		return true;
	}

	path.add(node);

	for(int edge: adjacency.get(node)) {
		if(!this.dfs(edge, adjacency, path)) {
			return false;
		}		
	}

	adjacency.put(node, new ArrayList<>());
	path.remove(node);

	return true;
}

/*

[[0,1],[0,2],[1,2]]
               ^                  
[{0,(1,2)},{1,(2)}]

*/

private Map<Integer, List<Integer>> initAdjacencyList(int[][] prerequisites) {
	Map<Integer, List<Integer>> adjacency = new HashMap<>();


	for(int[] edge: prerequisites) {
		adjacency.putIfAbsent(edge[0], new ArrayList<>());
		adjacency.get(edge[0]).add(edge[1]);
	}

	return adjacency;
}


}















