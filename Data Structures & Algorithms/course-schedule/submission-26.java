class Solution {

/*

I'm thinking of using graph. I going to need to have a Set<Integer> to save the node already cross so the courses. At the end i'm going to compare the size of the path and the numCourse to be sure that i have assisted to all of them.
I'm thinking of construct the adjency list from prerequisites input.
So with a main loop i'm going to run from 0 to numCourse.
recursively with dfs, i'm going to get the prerequisites from index i of the loop and track the order, add each visited courses in the set. If there two time the same node in a path, it's a cycle graphe and so i'm going to return false.
I think i need back tracking two avoid pollutate the run of each branch from the main loop.

time: O(V + E), where V is the number of vertex and E the number of edges, and so i'm going to run through all the edges of each vertex once.
space: O(V) V is the number of vertex, so in worst case where all the vertex are connected each other as a linked list, we are going to have in call stack V call, plus we are going to store in a map in worst case all the Vertex same for the path

[0,1][0,2][1,2][3,2]
[{0,(1,2)}, {1,(2)}]


                     1
                   / 
                   0

                  1
                 /
                 0
                /
                1



*/


public boolean canFinish(int numCourses, int[][] prerequisites) {
	Map<Integer, List<Integer>> adjency = this.initAdjency(prerequisites);
	Set<Integer> path = new HashSet<>();

	for(int i = 0; i < numCourses; i++) {
		if(!this.dfs(adjency, i, path)) {
			return false;
		}
	}

	return true;
}

/*

[0,1][0,2][1,2][3,2][2,(0)]
           ^
[{0,(1,2)},{1,(2)},{2,(0)},{3,(2)}]
  1  2      3  4    5  6

0 1 2 3
^
path=[0,1,2]
*/


/*
[1,0],[2,1]
[{1,(0)}, {2,(1,0)}]
           1  2
0 1 2
    ^
path=[2,1]

*/


private boolean dfs(Map<Integer, List<Integer>> adjency, int node, Set<Integer> path) {
	if(path.contains(node)) {
		return false;
	}

	if(!adjency.containsKey(node)) {
		return true;
	}

	path.add(node);

	for(int edge: adjency.get(node)) {
		if(!this.dfs(adjency, edge, path)) {
			return false;
		}
	}
    adjency.put(node, new ArrayList<>());
	path.remove(node);
	return true;
}

/*

[0,1][0,2][1,2][3,2]
           ^
[{0,(1,2)},{1,(2)},{3,(2)}]
*/

private Map<Integer, List<Integer>> initAdjency(int[][] prerequisites) {
	Map<Integer, List<Integer>> adjency = new HashMap<>();

	for(int[] edge : prerequisites) {
		adjency.putIfAbsent(edge[0], new ArrayList<>());
		adjency.get(edge[0]).add(edge[1]);
	}

	return adjency;
}



}








