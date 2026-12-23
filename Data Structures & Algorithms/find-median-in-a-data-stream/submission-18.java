class MedianFinder {


/*

1-2-3-4

max=1
min=2-3-4


time:O(nlogn)
space: O(1) for auxiliary space and for global space: O(n)

*/

PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

public MedianFinder() {
    
}

private void rebalanceHeaps() {
	if(maxHeap.size() > minHeap.size() + 1) {
		minHeap.add(maxHeap.remove());
	} else if(minHeap.size() > maxHeap.size() + 1) {
		maxHeap.add(minHeap.remove());
	}
}
/*
1-3-2
    ^
max=1
min=23

*/
public void addNum(int num) {
	if(maxHeap.isEmpty() || num <= maxHeap.peek()) {
		maxHeap.add(num);
	} else {
		minHeap.add(num);
	}

	this.rebalanceHeaps();
}



/*
1-3-2
max=1
min=3

*/
public double findMedian() {
	if((minHeap.size() + maxHeap.size()) % 2 > 0) {
		if(minHeap.size() > maxHeap.size()) {
			return minHeap.peek();
		} else {
			return maxHeap.peek();
		}
	} else {
		return (double) (minHeap.peek() + maxHeap.peek()) / 2;
	} 
}
}
