class Solution {
public int leastInterval(char[] tasks, int n) {
	
	//"A","A","A","B","C" // n = 3
	//[3,1,1,...,0]
	int[] dictionary = instanciateDico(tasks);
	//[3,1,1,...,0]
	PriorityQueue<Integer> maxHeap = instanciateMaxHeap(dictionary);
	//[3,1,1]// n = 3
	Deque<int[]> deque = new ArrayDeque<>();
	int counter = 0;

	//[]// n = 3
	// ^
	//{[1,]}
	//counter=5//1
	//A-B-C-A
	while(!maxHeap.isEmpty() || !deque.isEmpty()) {
		counter++;
		if (!maxHeap.isEmpty()) {
			int currentValue = maxHeap.poll() - 1;
			if (currentValue > 0) {
				deque.addLast(new int[] {currentValue, counter + n});
			}			

		}
		if (!deque.isEmpty()) {
			if (deque.getFirst()[1] == counter) {
				maxHeap.add(deque.removeFirst()[0]);
			}
		}


	}	

	return counter;

}

private int[] instanciateDico(char[] tasks) {
	
	int[] dictionary = new int[26];

	for(char c: tasks) {
		dictionary[c - 'A']++;
	}

	return dictionary;
}


private PriorityQueue<Integer> instanciateMaxHeap(int[] dico) {
	
	PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

	for(int freq : dico) {
        if (freq > 0) {
            maxHeap.add(freq);
        }
	}
	return maxHeap;
}
}
