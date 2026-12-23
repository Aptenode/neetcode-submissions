class Solution {

/*


"A","A","A","B","C"
 ^
[3,1,1,...,0]

n=3
cpu=9
maxHeap[]
deque[]

time:O(nlogk)
space:O(n)


*/

private final int TASK_REMAINING = 0;
private final int NEXT_AVAILABILTY = 1;

/*

"A","A","A","B","C"
 ^
[3,1,1,...,0]
     ^
n=3
cpu=9
maxHeap[]
deque[]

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
				deque.addLast(new int[] {remaining, cpu + n});
			}
		}

		if(!deque.isEmpty() && deque.getFirst()[NEXT_AVAILABILTY] == cpu) {
			maxHeap.add(deque.removeFirst()[TASK_REMAINING]);
		}
	
	}

	return cpu;
}

/*

"A","A","A","B","C"
 ^
[3,1,1,...,0]
     ^
maxHeap[3,1,1]

*/

private PriorityQueue<Integer> initMaxHeap(char[] tasks) {
	PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
	
	int[] frequencies = new int[26];
		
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
