class Solution {

/*

time: O(ElogV)
space: O(V+E)

*/

private final int SOURCE = 0;
private final int TARGET = 1;
private final int WEIGHT = 2;

/*
[[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1
[{1,([2,1],[4,4])} ,{2,([3,1])},{3,([4,1])},{4,()}]
 ^
heap=[[3,2][4,4]]
v=[1,2;3]
record=2

*/

public int networkDelayTime(int[][] times, int n, int k) {
 	
	Map<Integer, List<int[]>> adjacency = this.initAdjacency(n);
	this.fillAdjacency(times, adjacency);
	
	PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
	Set<Integer> visited = new HashSet<>();
	int record = 0;

	minHeap.add(new int[] {k, 0});

	while(!minHeap.isEmpty()) {
		int[] node = minHeap.remove();
		int nodeValue = node[0];
		int nodeWeight = node[1];
		
		if(visited.contains(nodeValue)) {
			continue;
		}

		visited.add(nodeValue);
		
		record = Math.max(record, nodeWeight);
		
		if(visited.size() == n) {
			return record;
		}

		for(int[] element: adjacency.get(nodeValue)) {
			if(!visited.contains(element[0])) {
				minHeap.add(new int[] {element[0], nodeWeight + element[1]});
			}
		}

	}	
		

	return -1;
}


/*
[[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1
                            ^

[{1,([2,1],[4,4])} ,{2,([3,1])},{3,([4,1])},{4,()}]

*/

private void fillAdjacency(int[][] times, Map<Integer, List<int[]>> adjacency) {
	for(int[] time: times) {
		adjacency.get(time[SOURCE]).add(new int[] {time[TARGET], time[WEIGHT]});
	}

}


/*
[[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1

[{1,()} ,{2,()},{3,()},{4,()}]

*/

private Map<Integer, List<int[]>> initAdjacency(int n) {
	Map<Integer, List<int[]>> adjacency = new HashMap<>();
	for(int i = 1; i <= n; i++) {
		adjacency.put(i, new ArrayList<>());
	}
	
	return adjacency;
}

}
