class MedianFinder {

/*
time: O(log n), where n is the number of all the value inserted in the heaps for insertion we have to rebalance when the gap between the two heap is Superior to 2. the cost of an insertion in a heap is log n.
space: O(n), we store all the values in two heap.

*/

private PriorityQueue<Integer> minHeap = new PriorityQueue<>(Collections.reverseOrder());
private PriorityQueue<Integer> maxHeap = new PriorityQueue<>();

public MedianFinder() {
    
}

/*

123
   ^

minheap=1
[0->]
maxheap=23
[<-10]
*/

public void addNum(int num) {
	if(!minHeap.isEmpty() && num > minHeap.peek()) {
		maxHeap.add(num);
	} else {
		minHeap.add(num);
	}

	if(maxHeap.size() > minHeap.size() + 1 || minHeap.size() > maxHeap.size() + 1) {
		if(maxHeap.size() > minHeap.size()) {
			minHeap.add(maxHeap.poll());
		} else {
			maxHeap.add(minHeap.poll());
		}
	}

}

public double findMedian() {
	int total = maxHeap.size() +  minHeap.size();
	if(total % 2 > 0) {
		if(maxHeap.size() > minHeap.size()) {
			return maxHeap.peek();
		} else {
			return minHeap.peek();
		}
	} else {
		int max = maxHeap.peek();
		int min = minHeap.peek();
	
		return ((double) (max + min) / 2);
	}
    
}
}