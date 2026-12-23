class Solution {

public boolean canFinish(int numCourses, int[][] prerequisites) {
	Map<Integer, List<Integer>> adjency = this.initAdjencyList(prerequisites);
	Set<Integer> path = new HashSet<>();

	for(int i = 0; i < numCourses; i++) {
		if(!this.dfs(i, adjency, path)) {
			return false;
		}
	}
	return true;
}


/*

	0
       / \
      1   2
     /
    0

        0
       / \
      1-> 2

[0,1][0,2][1,2]
{0,()}}{1,()}}
path=

*/

private boolean dfs(int course, Map<Integer, List<Integer>> adjency, Set<Integer> path) {
	if(path.contains(course)) {
		return false;
	}

	if(!adjency.containsKey(course)) {
		return true;
	}

	path.add(course);


	for(int edge: adjency.get(course)) {
		if(!this.dfs(edge, adjency, path)) {
			return false;
		}
	}
	
	adjency.put(course, new ArrayList());
	path.remove(course);
	
	return true;
}

// [0,1][1,0][0,2]
//  ^
// {0,(1,2)}{1,(0)}


private Map<Integer, List<Integer>> initAdjencyList(int[][] edges) {
	Map<Integer, List<Integer>> adjency = new HashMap<>();

	for(int[] edge: edges) {
		adjency.putIfAbsent(edge[0], new ArrayList<>());
		adjency.get(edge[0]).add(edge[1]);
	}

	return adjency;
}

}
