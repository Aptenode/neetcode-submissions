class Solution {

/*     
    time: O(nlog(n))
    space: O(n)

"A","A","A","B","C"   n=3
A=3
B=1
C=1


A-B-C-.-A-.-.-.-A
1 2 3 4 5 6 7 8

maxHeap=[]
deque[]

cpu=9

*/

private final int REMAINING = 0;
private final int COOLDOWN = 1;

public int leastInterval(char[] tasks, int n) {
	int cpu = 0;
	PriorityQueue<Integer> maxHeap = initMaxHeap(tasks);
	Deque<int[]> deque = new ArrayDeque<>();

	while(!maxHeap.isEmpty() || !deque.isEmpty()) {
		cpu++;

		if(!maxHeap.isEmpty()) {
			int taskRemaining = maxHeap.remove() - 1; 
			if(taskRemaining > 0) {
				deque.addLast(new int[] {taskRemaining, cpu + n});
			}
		}

		if(!deque.isEmpty()) {
			int[] task = deque.getFirst();
			if(task[COOLDOWN] == cpu) {
				deque.removeFirst();
				maxHeap.add(task[REMAINING]);
			}
		}
	}

	return cpu;
}


/*
"A","A","A","B","C"   
                 ^
[3,1,1,...]


[3,1,1]
*/

private PriorityQueue<Integer> initMaxHeap(char[] tasks) {
	PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
	int[] frequencies = new int[26];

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
