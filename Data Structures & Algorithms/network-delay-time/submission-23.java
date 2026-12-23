class Solution {

/*
time: O(??)
space: O(V+E)


[[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1

{1,([2,1],[4,4])}{2,[3,1]}{3,[4,1]}


minHeap[,(4,4)]

set[1,2,3,4]

*/

private final int SOURCE = 0;
private final int TARGET = 1;
private final int WEIGHT = 2;

private final int NODE_VALUE = 0;
private final int NODE_WEIGHT = 1;


/*

[[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1

{1,([2,1],[4,4])}{2,[3,1]}{3,[4,1]}


minHeap[(4,3)(4,4)]
time=3

set[1,2,3,4]


*/

public int networkDelayTime(int[][] times, int n, int k) {
	
	Map<Integer, List<int[]>> adjacency = this.initAdjacency(times);
	PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[NODE_WEIGHT], b[NODE_WEIGHT]));
	Set<Integer> visited = new HashSet<>();	

	minHeap.add(new int[] {k, 0});

	while(!minHeap.isEmpty()) {
		int[] current = minHeap.remove();
		int node = current[NODE_VALUE];
		int nodeWeight = current[NODE_WEIGHT];
		
		if(visited.contains(node)) {
			continue;
		}

		visited.add(node);


		if(visited.size() == n) {
			return nodeWeight;
		}
		
		if(!adjacency.containsKey(node)) {
			continue;
		}
		
		for(int[] edge: adjacency.get(node)) {
			if(!visited.contains(edge[NODE_VALUE])) {
				minHeap.add(new int[] {edge[NODE_VALUE], nodeWeight + edge[NODE_WEIGHT]});
			}
		}
		
	}

	return -1;
		
}

private Map<Integer, List<int[]>> initAdjacency(int[][] times) {
	Map<Integer, List<int[]>> adjacency = new HashMap<>();

	for(int[] time: times) {
		adjacency.putIfAbsent(time[SOURCE], new ArrayList());
		adjacency.get(time[SOURCE]).add(new int[] {time[TARGET], time[WEIGHT]});		
	}

	return adjacency;
}

}

