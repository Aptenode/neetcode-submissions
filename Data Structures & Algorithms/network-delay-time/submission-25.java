class Solution {

/*     
    time: O(ElogE) = O(ElogV^2) = O(2ElogV) = O(ElogV)
    space: O(V+E)


[1,2,1],[2,3,1],[1,4,4],[3,4,1]]



	

*/

private final int SOURCE = 0;
private final int TARGET = 1;
private final int WEIGHT = 2;

private final int NODE_VALUE = 0;
private final int NODE_WEIGHT = 1;


/*
 [[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1
 [{1,([2,1][4,4])}{2,([3,1])}{3,([4,1])}]

min=[(1,0)]
set=[1]


*/
public int networkDelayTime(int[][] times, int n, int k) {
	Map<Integer, List<int[]>> adjacency = initAdjacency(times);
	Set<Integer> visited = new HashSet<>();
	PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[NODE_WEIGHT], b[NODE_WEIGHT]));
	
	minHeap.add(new int[] {k, 0});

	while(!minHeap.isEmpty()) {
		int[] node = minHeap.remove();
		if(visited.contains(node[NODE_VALUE])) {
			continue;
		} 

		visited.add(node[NODE_VALUE]);

		if(visited.size() == n) {
			return node[NODE_WEIGHT];
		}

		if(!adjacency.containsKey(node[NODE_VALUE])) {
			continue;
		}

		for(int[] edge: adjacency.get(node[NODE_VALUE])) {
			if(!visited.contains(edge[NODE_VALUE])) {
				minHeap.add(new int[] {edge[NODE_VALUE], node[NODE_WEIGHT] + edge[NODE_WEIGHT]});
			}
		}
	}

	return -1;
}

/*

[1,2,1],[2,3,1],[1,4,4],[3,4,1]]
        ^
 [{1,([2,1][4,4])}{2,([3,1])}{3,([4,1])}]
*/

private Map<Integer, List<int[]>> initAdjacency(int[][] times) {
	Map<Integer, List<int[]>> adjacency = new HashMap<>();

	for(int[] time: times) {
		adjacency.putIfAbsent(time[SOURCE], new ArrayList<>());
		adjacency.get(time[SOURCE]).add(new int[] {time[TARGET], time[WEIGHT]});
	}

	return adjacency;
}

}
