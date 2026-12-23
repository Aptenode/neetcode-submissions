class Solution {

/*     
    time: O(Elog(E)) = Elog(V^2) = 2Elog(V) = Elog(V)
    space: O(V+E)

times = [[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1
                                    ^ 


[{1,([2,1][4,4])}{2,([3,1])}{3,([4,1])}]


                   1
              1 /     \ 4
               2       4 
              1 \     / 1
                   3   


*/

private final int SOURCE = 0;
private final int TARGET = 1;
private final int WEIGHT = 2;

private final int NODE_VALUE = 0;
private final int NODE_WEIGHT = 1;

/*

                   1
              1 /     \ 4
               2       4 
              1 \     / 1
                   3   

[{1,([2,1][4,4])}{2,([3,1])}{3,([4,1])}]  n = 4, k = 1

min=[(4,3),(4,4)]
vis=[1,2,3,4]


*/

public int networkDelayTime(int[][] times, int n, int k) {
	Map<Integer, List<int[]>> adjacency = initAdjacency(times);
	PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[NODE_WEIGHT], b[NODE_WEIGHT]));
	Set<Integer> visited = new HashSet<>();
	
	minHeap.add(new int[] {k, 0});
	
	while(!minHeap.isEmpty()) {
		int[] element = minHeap.remove();
		int nodeValue = element[NODE_VALUE];
		int nodeWeight = element[NODE_WEIGHT];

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
			int edgeValue = edge[NODE_VALUE];
			int edgeWeight = edge[NODE_WEIGHT];
			if(!visited.contains(edgeValue)) {
				minHeap.add(new int[] {edgeValue, nodeWeight + edgeWeight});
			}
		}

	}

	return -1;
}

/*
times = [[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1
                            ^

[{1,([2,1][4,4])}{2,([3,1])}{3,([4,1])}]

*/

private Map<Integer, List<int[]>> initAdjacency(int[][] times) {
	Map<Integer, List<int[]>> adjacency = new HashMap<>();

	for(int[] time :times) {
		adjacency.putIfAbsent(time[SOURCE], new ArrayList<>());
		adjacency.get(time[SOURCE]).add(new int[] {time[TARGET], time[WEIGHT]});
	}

	return adjacency;
}

}
