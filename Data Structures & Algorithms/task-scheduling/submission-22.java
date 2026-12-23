class Solution {
public int leastInterval(char[] tasks, int n) {
	int[] frequencies = instanciateFrequencies(tasks);
	PriorityQueue<Integer> heap =  instanciateHeap(frequencies);
	Deque<int[]> deque = new ArrayDeque<>();
	int counter = 0;


	//"A","A","A","B","C"
	//freq[3,1,1,0,...,0]
	//heap[3,1,1]



	//"A","A","A","B","C"
	//heap[]//deque[(1,6)]//counter=3
	while(!heap.isEmpty() || !deque.isEmpty()) {
		counter++;
		if (!heap.isEmpty()) {
			int currentLap = heap.poll() - 1;
			if (currentLap > 0) {
				deque.addLast(new int[] {currentLap, counter + n})	;
			}
		}
		if(!deque.isEmpty()) {
			int[] currentLap = deque.getFirst();
			if(currentLap[1] == counter) {
				heap.add(currentLap[0]);
				deque.removeFirst();
			}
		}
	}

	return counter;
}


private int[]  instanciateFrequencies(char[] tasks) {
	int[] frequencies = new int[26];
	for(char task : tasks) {
		frequencies[task - 'A']++;	
	}
	return frequencies;
}

private PriorityQueue<Integer> instanciateHeap(int[] frequencies) {
	PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
	for(int freq : frequencies) {
		if (freq > 0) {
			heap.add(freq);	
		}
	}
	return heap;
}
}
