class Solution {
public boolean canFinish(int numCourses, int[][] prerequisites) {
	Map<Integer, List<Integer>> adjencyList = this.initAdjencyList(prerequisites);
	Set<Integer> path = new HashSet<>();
 	
	for(int i = 0; i < numCourses; i++) {
		if(!this.dfs(adjencyList, path, i)) {
			return false;
		}
	}   

	return true;
}

// [0, 1][1,2][0,2]

// 2 -> 1 - 0


// [{0, (1,2)},{1, (2)}]
// path=0,1
// course=0

private boolean dfs(Map<Integer, List<Integer>> adjencyList, Set<Integer> path, int course) {
	if(path.contains(course)) {
		return false;
	}

	if(!adjencyList.containsKey(course)) {
		return true;
	}

	path.add(course);


	for(int edge : adjencyList.get(course)) {
		if(!this.dfs(adjencyList, path, edge)) {
			return false;
		}
	}

	adjencyList.put(course, new ArrayList<>());
	path.remove(course);
	
	return true;

}


// [0, 1][1,2][0,2]


// [{0, (1,2)},{1, (2)}]

private Map<Integer, List<Integer>> initAdjencyList(int[][] prerequisites) {
	Map<Integer, List<Integer>> adjency = new HashMap<>();

	for(int[] edge : prerequisites) {
		adjency.putIfAbsent(edge[0], new ArrayList<>());
		adjency.get(edge[0]).add(edge[1]);
	}


	return adjency;
}


}
