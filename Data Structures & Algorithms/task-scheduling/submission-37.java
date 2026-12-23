class Solution {

/*

["A","A","A","B","C"], n = 3


time: O(n)
space: O(1)


*/

private final int TASK_REMAINING = 0;
private final int TIME_TO_MOVE_TO_MAX_HEAP = 1;


/*
["A","A","A","B","C"], n = 3

cpu=9
[{1}]
[[{}]]


*/


public int leastInterval(char[] tasks, int n) {
	PriorityQueue<Integer> maxHeap = this.initMaxHeap(tasks);
	Deque<int[]> deque = new ArrayDeque<>();
	int cpu = 0;
	
	while(!maxHeap.isEmpty() || !deque.isEmpty()) {
		cpu++;

		if(!maxHeap.isEmpty()) {
			int remaining = maxHeap.remove() - 1;
			if(remaining > 0) {
				int timeToMoveToMaxHeap = cpu + n;
				deque.addLast(new int[] {remaining, timeToMoveToMaxHeap});
			}
		}

		if(!deque.isEmpty() && deque.getFirst()[TIME_TO_MOVE_TO_MAX_HEAP] == cpu) {
			int[] element = deque.removeFirst();
			maxHeap.add(element[TASK_REMAINING]);
		}

	}


	return cpu;
}


/*

["A","A","A","B","C"], n = 3
                       ^
[3,1,1,...,0]

[{3,1,1}]

*/

private PriorityQueue<Integer> initMaxHeap(char[] tasks) {
	int[] frequencies = new int[26];
	PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

	for(char task: tasks) {
		frequencies[task - 'A']++;
	}

	for(int freq : frequencies) {
		if(freq > 0) {
			maxHeap.add(freq);
		}
	}	
	return maxHeap;
}



}
