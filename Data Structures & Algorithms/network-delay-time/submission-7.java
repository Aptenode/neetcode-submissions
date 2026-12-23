class Solution {

/*

          1
      1 /   \ 4
       2     4
      1 \   / 1
          3
*/


private final static int SOURCE = 0;
private final static int TARGET = 1;
private final static int WEIGHT = 2;



/*

          1
      1 /   \ 4
       2     4
      1 \   / 1
          3

v=[1,2,3,4]
s=3
heap=[{4,4}]
*/

public int networkDelayTime(int[][] times, int n, int k) {
	int smallestTime = 0;
	PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
	Set<Integer> visited = new HashSet<>();

 	Map<Integer, List<int[]>> adjacency = this.initAdjacency(n);
	this.fillAdjacency(times, adjacency);
	
	minHeap.add(new int[] {k, 0});

	while(!minHeap.isEmpty()) {
		int[] element = minHeap.remove();
		int node = element[0];
		int weight = element[1];

		if(visited.contains(node)) {
			continue;
		}

		visited.add(node);

		smallestTime = Math.max(smallestTime, weight);

		if(visited.size() == n) {
			return smallestTime;
		}

		for(int[] edge: adjacency.get(node)) {
			int edgeValue = edge[0];
			if(!visited.contains(edgeValue)) {
				minHeap.add(new int[] {edgeValue, weight + edge[1]});
			}
		}				
	}
	
	return -1;
}


private void fillAdjacency(int[][] times, Map<Integer, List<int[]>> adjacency) {

	for(int[] time: times) {
		adjacency.get(time[SOURCE]).add(new int[] {time[TARGET], time[WEIGHT]});
	}

}


private Map<Integer, List<int[]>> initAdjacency(int n) {
	Map<Integer, List<int[]>> adjacency = new HashMap<>();

	for(int i = 1; i <= n; i++) {
		adjacency.put(i, new ArrayList<>());
	}

	return adjacency;
}

}
