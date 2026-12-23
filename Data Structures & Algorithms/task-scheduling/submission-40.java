class Solution {


/*

"A","A","A","B","C"], n = 3

A B C - A - - - A

time: O(n)
space: O(1)


*/

private final int TASK_REMAINING = 0;
private final int CPU_COOLDOWN = 1;


/*

"A","A","A","B","C"], n = 3

A B C - A - - - A

heap=[1]
      ^
deque[{}]
cpu=9

*/

public int leastInterval(char[] tasks, int n) {
 	PriorityQueue<Integer> maxHeap = this.initMaxHeap(tasks);
	Deque<int[]> deque = new ArrayDeque<>();
	int cpu = 0;
		
	while(!maxHeap.isEmpty() || !deque.isEmpty()) {
		cpu++;
		if(!maxHeap.isEmpty() ) {
			int remaining = maxHeap.remove() - 1;
			if(remaining > 0) {
				deque.addLast(new int[] {remaining, cpu + n});
			}
		}

		if(!deque.isEmpty() && deque.getFirst()[CPU_COOLDOWN] == cpu) {
			int remaining = deque.removeFirst()[TASK_REMAINING];
			maxHeap.add(remaining);
		}
	}

	return cpu;
}

/*

"A","A","A","B","C"]
     ^
[3,1,1,...]

heap=[3,1,1]
*/

private PriorityQueue<Integer> initMaxHeap(char[] tasks) {
	PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
	
	int[] frequencies = new int[26];

	for(char task : tasks) {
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
