class Solution {

/*     
    time: O(ElogV)
    space: O(ElogV)


1. adjacency
2. init (min-heap, set)
3. bfs (init with start point)

[1,2,1],[2,3,1],[1,4,4],[3,4,1]





*/

private final int SOURCE = 0;
private final int TARGET = 1;
private final int WEIGHT = 2;

private final int NODE_VALUE = 0;
private final int NODE_WEIGHT = 1;



/*
[1,2,1],[2,3,1],[1,4,4],[3,4,1] n=4, k=1
 ^

map=[{1,({2,1}, {4,4})}{2,({3,1})}{1,({2,1})}, {3,({4,1})}]
                        1   2
heap=[(4,3)(4,4)]
set=[1,2,3,4]
*/


public int networkDelayTime(int[][] times, int n, int k) {
	Map<Integer, List<int[]>> adjacency = initAdjacency(times);
	Set<Integer> visited = new HashSet<>();
	PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a[NODE_WEIGHT], b[NODE_WEIGHT]));
	
	minHeap.add(new int[] {k, 0});

	while(!minHeap.isEmpty()) {
		int[] node = minHeap.remove();
		int nodeValue = node[NODE_VALUE];
		int nodeWeight = node[NODE_WEIGHT];
		
		if(visited.contains(nodeValue)) {
			continue;
		}

		visited.add(nodeValue);

		if(visited.size() == n) {
			return nodeWeight;
		}

		if(!adjacency.containsKey(nodeValue)) {
			continue;
		}

		for(int[] edge: adjacency.get(nodeValue)) {
			if(visited.contains(edge[NODE_VALUE])) {
				continue;
			}

			minHeap.add(new int[] {edge[NODE_VALUE], nodeWeight + edge[NODE_WEIGHT]});
		}
	}

	return -1;
}

/*
[1,2,1],[2,3,1],[1,4,4],[3,4,1]
                  ^

map=[{1,({2,1}, {4,4})}{2,({3,1})}{1,({2,1})}, {3,({4,1})}]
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
