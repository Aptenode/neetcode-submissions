class Solution {


/*

I'm thinking of graph and doing it with dfs. I'm going to use and ajendcy list as shape of map to save/store vertex and edges and a set to know if there is any cycle on a path. We are going to backtrack at the end of a path. We want to know if it's DAG or not.


[0,1][1,2][0,2]


         
time: O(V+E) where V is the number of Vertex and E the number Edges, we are going to run through all vertex and edges to verify if there is any cycle in path.

space: O(V) where V is the number of vertex, corresponding of the number of call in the call stack. in worst case where the graph look like a linked list the number of node is going to be the number of call in the call stack. In addition we are going to use an Map<Interger, List<Integer>> that is going to store in worst case all V and all associated E. So it's going to go to  O(V + E) => O(V) +  O(V + E) =>  O(V + E);



*/

public boolean canFinish(int numCourses, int[][] prerequisites) {
    	Map<Integer, List<Integer>> adjency = this.intiAdjencyList(prerequisites);
	Set<Integer> path = new HashSet<>();


	for(int i = 0; i < numCourses; i++) {
		if(!this.dfs(i, adjency, path)) {
			return false;
		}
	}

	return true;
}
/*
[0,1][1,2][0,2][0,3][3,0]
[{0,(1,2,3)}, {1,(2)}, {3,(0)}]
  1      2
i=0;
path[0,3]
*/

private boolean dfs(int node, Map<Integer, List<Integer>> adjency, Set<Integer> path) {
	if(path.contains(node)) {
		return false;
	}

	if(!adjency.containsKey(node)) {
		return true;
	}

	path.add(node);

	for(int edge: adjency.get(node)) {
		if(!this.dfs(edge, adjency, path)) {
			return false;
		}
	}
	
	adjency.put(node, new ArrayList<>());
	path.remove(node);
	return true;
}


/*
[0,1][1,2][0,2]
           ^

[{0,(1,2)}, {1,(2)}]
*/

private Map<Integer, List<Integer>> intiAdjencyList( int[][] prerequisites) {
	Map<Integer, List<Integer>> adjency = new HashMap<>();

	for(int[] edge : prerequisites) {
		adjency.putIfAbsent(edge[0], new ArrayList<>());
		adjency.get(edge[0]).add(edge[1]);
	}	
	
	return adjency;
}


}







