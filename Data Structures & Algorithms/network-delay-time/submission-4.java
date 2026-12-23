class Solution {

/*

              1
          1 /   \ 4
           2     4
         1  \   / 1
              3



time: O(E log V)
space: O(V*E)


*/


private final static int SOURCE = 0;
private final static int TARGET = 1;
private final static int WEIGHT = 2;


/*

              1
          1 /   \ 4
           2     4
         1  \   / 1
              3

 [{1,([2,1],[4,4])},{2,([3,1])}{3,([4,1])}{4,([])}]

heap[{4,4}]
v[1,2,3,4]
record=3
*/


public int networkDelayTime(int[][] times, int n, int k) {
	PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
	Set<Integer> visited = new HashSet<>();
	int record = 0;


	Map<Integer, List<int[]>> adjacency = this.initAdjacencyList(n);
	this.fillAdjacencyList(times, adjacency);

	minHeap.add(new int[] {k, 0});


	while(!minHeap.isEmpty()) {
		int[] current = minHeap.remove();

		int edge = current[0];
		int weight = current[1];
		
		if(visited.contains(edge)) {
			continue;
		}
		
		visited.add(edge);

		record = Math.max(record, weight);

		if(visited.size() == n){
			return record;
		}
		
		for(int[] neighbor: adjacency.get(edge)) {
			
			if(!visited.contains(neighbor[0])) {
				minHeap.add(new int []{neighbor[0], record + neighbor[1]});
			}
		}

		
		
	}

	
	return -1;
   
}


/*
 times = [[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1
            ^
 [{1,([2,1])},{2,([3,1])}{3,([4,1])}{4,([])}]

*/


private void fillAdjacencyList(int[][] times, Map<Integer, List<int[]>> adjacency) {
	for(int[] time: times) {
		adjacency.get(time[SOURCE]).add(new int[] {time[TARGET], time[WEIGHT]});
	}
}

/*
 times = [[1,2,1],[2,3,1],[1,4,4],[3,4,1]], n = 4, k = 1
            
 [{1,()},{2,()}{3,([])}{4,([])}]

*/


private Map<Integer, List<int[]>> initAdjacencyList(int n) {
	Map<Integer, List<int[]>> adjacency = new HashMap<>();

	for(int i = 1; i <= n; i++) {
		adjacency.put(i, new ArrayList<>());
	}

	return adjacency;
}

}