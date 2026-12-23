class Solution {

/*

time: O(ElogV)
space: (V+E)


*/

private final int SOURCE = 0;
private final int TARGET = 1;
private final int WEIGHT = 2;


/*
                1
            1/    \4
            2      4
            1\    /1
                3

 [[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1
                              ^

[{1,[(2,1),(4,4)]},{2,[(3,1),]},{3,[(4,1),]},{4,()}]
[[4,4]]
[1,2]
smallestWay=1
*/

public int networkDelayTime(int[][] times, int n, int k) {
	int smallestWay = 0;
	Set<Integer> visited = new HashSet<>();
	PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
	
	Map<Integer, List<int[]>> adjacency = initAdjacency(n);
	this.fillAdjacency(times, adjacency);

	minHeap.add(new int[] {k, 0});

	while(!minHeap.isEmpty()) {
		int[] node = minHeap.remove();
		int nodeValue = node[0];
		int nodeWeight = node[1];

		if(visited.contains(nodeValue)) {
			continue;
		}

		visited.add(nodeValue);

		smallestWay = Math.max(smallestWay, nodeWeight);

		if(visited.size() == n) {
			return smallestWay;
		}


		for(int[] edge: adjacency.get(nodeValue)) {
			if(!visited.contains(edge[0])) {
				minHeap.add(new int [] {edge[0], nodeWeight + edge[1]});
			}
		}
	}

	
	return -1;
}

/*
                1
            1/    \4
            2      4
            1\    /1
                3

 [[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1
                              ^

[{1,[(2,1),(4;4)]},{2,[(3,1),]},{3,[(4,1),]},{4,()}]
*/


private void fillAdjacency(int[][] times, Map<Integer, List<int[]>> adjacency) {
	
	for(int[] time: times) {
		adjacency.get(time[SOURCE]).add(new int[] {time[TARGET], time[WEIGHT]});
	}

}

/*
                1
            1/    \4
            2      4
            1\    /1
                3
 [[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1

[{1,()},{2,()},{3,()},{4,()}]

*/

private Map<Integer, List<int[]>> initAdjacency(int n) {
	Map<Integer, List<int[]>> adjacency = new HashMap<>();

	for(int i = 1; i <= n; i++) {
		adjacency.put(i, new ArrayList<>());
	}
	
    return adjacency;
}

}
