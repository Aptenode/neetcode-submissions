class Solution {

/*

time: O(n), where n is the number of element in the input, i'm going to get the frequency of each letter. Add each frequency in a heap. And use a deque two pause the frequency when it can't be decrease to cooldown. So i'm running through each input's value only once.
space: O(1) where the input, are store of frequency of 26 letters maximum, despite the fact i'm going to use Heap or Deque, it's bases one int[] of 26 possibilities

*/


/*
"A","A","A","B","C"
heap[]
     ^
1
deque[[1,9]]
cpu=8
n=3

*/


public int leastInterval(char[] tasks, int n) {
	int cpu = 1;
	
	PriorityQueue<Integer> maxHeap = this.initMaxHeap(tasks);
	Deque<int[]> deque = new ArrayDeque<>();
	
	while(!maxHeap.isEmpty() || !deque.isEmpty()) {
		if(!maxHeap.isEmpty()) {
			int task = maxHeap.poll() - 1;
			if (task > 0) {
				//check the cpu + n
				deque.addLast(new int[] {task, cpu + n + 1});			
			}
		}
		if(!deque.isEmpty()) {
			int[] task = deque.getFirst();
			//check the cpu + 1
			if (task[1] == cpu + 1) {
				deque.removeFirst();
				maxHeap.add(task[0]);
			}
		}
		if(!maxHeap.isEmpty() || !deque.isEmpty()) {
			cpu++;
		}
	}	
	

	return cpu;
}


private PriorityQueue<Integer> initMaxHeap(char[] tasks) {
	int[] frequencies = new int[26];
	PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

	for(char task : tasks) {
		frequencies[task - 'A']++;
	}
	
	for(int freq : frequencies) {
		if(freq != 0) {
			maxHeap.add(freq);
		}
	}

	return maxHeap;
}


}













