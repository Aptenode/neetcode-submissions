class Solution {
public int leastInterval(char[] tasks, int n) {

	//  ["A","A","A","B","C"], n = 3
	//maxHeap[] //deque[]

	PriorityQueue<Integer> maxHeap = this.initMaxHeap(tasks);

	//maxHeap[3,1,1] //deque[]

	Deque<int[]> deque = new ArrayDeque<>();
	int counter = 0;


	//maxHeap[1] // tmp [0
	//        ^ 
	//deque[[2,4]]
	//      ^ 
	//counter=3
	while(!maxHeap.isEmpty() || !deque.isEmpty()) {
		counter++;
		if (!maxHeap.isEmpty()) {
			int remainingTaskTime = maxHeap.poll() - 1;
			if (remainingTaskTime > 0) {
				deque.addLast(new int[] {remainingTaskTime, counter + n });
			}			
		}

		if (!deque.isEmpty()) {
			int[] taskInfos = deque.getFirst();
			//todo: check the +1
			if (taskInfos[1] == counter) {
				maxHeap.add(taskInfos[0]);
				deque.removeFirst();
			}
		}
	}

	return counter;

}

private PriorityQueue<Integer> initMaxHeap(char[] tasks) {
	
	//  ["A","A","A","B","C"]	
	//maxHeap[]


	PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
	
	
	int[] freqs = new int[26];
	//  ["A","A","A","B","C"]
	//                    ^
	//[3,1,1,...,0]

	for(char c : tasks) {
		freqs[c - 'A']++;
	}

	for(int freq : freqs) {
		if (freq > 0) {
			maxHeap.add(freq);
		}
	}

	//maxHeap[3,1,1]


	return maxHeap;

}


}
