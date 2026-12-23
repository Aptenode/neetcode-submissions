class Solution {
public boolean canFinish(int numCourses, int[][] prerequisites) {
    	Map<Integer, List<Integer>> edges = this.initEdges(prerequisites);
	Set<Integer> path = new HashSet<>();

	for(int i = 0; i < numCourses; i++) {
		if(!dfs(edges, path, i)) {
			return false;
		}
	}


	return true;
}

//numCourses = 3

//0,1
//0,2
//1,4
//1,2


	// 4 -> 2 -> 1 -> 0


	//  0
    //    / | \
    //      d d
    //      1-d2
    //      | /
	//  d
    //      4

private boolean dfs(Map<Integer, List<Integer>> edges, Set<Integer> path, int node) {
	if (path.contains(node)) {
		return false;
	}

	if(!edges.containsKey(node)) {
		return true;
	}	
	
	path.add(node);
	
	for(int edge : edges.get(node)) {
		if (!this.dfs(edges, path, edge)) {
			return false;
		}
	}

	edges.put(node, new ArrayList<>());
	path.remove(node);
	return true;
}

//[[0,1],[0,2],[1,2]]
//

private Map<Integer, List<Integer>> initEdges(int[][] prerequisites) {
	Map<Integer, List<Integer>> edges = new HashMap<>();
	
	for(int[] courses: prerequisites) {
		edges.putIfAbsent(courses[0], new ArrayList<>());
		edges.get(courses[0]).add(courses[1]);
	}

	return edges;
}


}

