class Solution {

/*
0 1



time: O(V+E)
space: O(V+E)

*/

private final int VERSTICE = 0;
private final int EDGE = 1;

private final boolean VALIDE = true;
private final boolean INVALIDE = false;


public boolean canFinish(int numCourses, int[][] prerequisites) {
 	Map<Integer, List<Integer>> adjacency = this.initAdjacency(prerequisites);
	Map<Integer, Boolean> path = new HashMap<>();

	for(int i = 0; i < numCourses; i++) {
		if(this.dfs(i, adjacency, path) == INVALIDE) {
			return INVALIDE;
		}
	}

	return VALIDE;
}

/*
numCourses = 2, prerequisites = [[0,1]]




                                    ^
adj=[{0,(1)}{1,(0)}]
              ^
path=[{0,INVALIDE}{1,INVALIDE}]

*/


private boolean dfs(int node, Map<Integer, List<Integer>> adjacency, Map<Integer, Boolean> path) {
	if(path.containsKey(node)) {
		return path.get(node);
	}

	if(!adjacency.containsKey(node)) {
		return VALIDE;
	}

	path.put(node, INVALIDE);


	for(int edge: adjacency.get(node)) {
		if(this.dfs(edge, adjacency, path) == INVALIDE) {
			return INVALIDE;
		}
	}
	
	path.put(node, VALIDE);
	return VALIDE;
}

/*
numCourses = 2, prerequisites = [[0,1]]
                                    ^
adj=[{0,(1)}]


*/


private Map<Integer, List<Integer>> initAdjacency(int[][] prerequisites) {
	Map<Integer, List<Integer>> adjacency = new HashMap<>();

	for(int[] element: prerequisites) {
		adjacency.putIfAbsent(element[VERSTICE], new ArrayList());
		adjacency.get(element[VERSTICE]).add(element[EDGE]);
	}

	return adjacency;
}
}
