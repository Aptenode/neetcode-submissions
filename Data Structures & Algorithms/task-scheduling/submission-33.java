class Solution {

/*



*/

private final int TASK_REMAINING = 0;
private final int AVAILABILITY_TIME = 1;



/*
tasks = ["X","X","Y","Y"], n = 2
              ^
 
cpu=3
maxHeap=[]
deque=[{1,4}]


*/

public int leastInterval(char[] tasks, int n) {
	PriorityQueue<Integer> maxHeap = this.initMaxHeap(tasks);
	Deque<int[]> deque = new ArrayDeque<>();
	int cpu = 0;

	while(!maxHeap.isEmpty() || !deque.isEmpty()) {
		cpu++;


		if(!maxHeap.isEmpty()) {
			int taskRemaining = maxHeap.remove() - 1;
			if(taskRemaining > 0) {
				int availabilityTime = cpu + n;
				deque.addLast(new int[] {taskRemaining, availabilityTime});
			}
		}

		if(!deque.isEmpty() && deque.getFirst()[AVAILABILITY_TIME] == cpu) {
			maxHeap.add(deque.removeFirst()[TASK_REMAINING]);
		}

	}

	return cpu;
}


/*
tasks = ["A","A","A","B","C"], n = 3
              ^

[3,1,1,...,0]
   ^
maxHeap=[3,1,1]

*/

private PriorityQueue<Integer> initMaxHeap(char[] tasks) {
	int[] frequencies = new int[26];
	PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

	for(char task: tasks) {
		frequencies[task - 'A']++;
	}

	for(int freq: frequencies) {
		if(freq > 0) {
			maxHeap.add(freq);
		}
	}


	return maxHeap;
}


}


























