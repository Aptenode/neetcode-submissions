class MedianFinder {

/*     
    addNum time: O(log n)
    addNum space: O(1) auxiliary space
    findMedian time: O(1)
    findMedian space: O(1) auxiliary space
    
    1 2 3

    maxH= 1,2
    minH= 
*/
    private PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    private PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

    public MedianFinder() {
        
    }
    
/*
1 2 3 4
      ^
    maxH=12
    minH=34

*/

    public void addNum(int num) {
        maxHeap.add(num);
        if(!minHeap.isEmpty() && maxHeap.peek() > minHeap.peek()) {
            minHeap.add(maxHeap.remove());
        }

        if(maxHeap.size() > minHeap.size() + 1) {
            minHeap.add(maxHeap.remove());
        }
        if(minHeap.size() > maxHeap.size() + 1) {
            maxHeap.add(minHeap.remove());
        }
    }

        
/*
1 2 3 4
      ^
    maxH=12
    minH=3

*/
    
    public double findMedian() {

        if(minHeap.size() == maxHeap.size()) {
            int maxRoot = maxHeap.peek();
            int minRoot = minHeap.peek();
            return (double) (maxRoot + minRoot) / 2;
        } else {
            int maxSize = Math.max(minHeap.size(), maxHeap.size());

            if(maxSize == minHeap.size()) {
                return minHeap.peek();
            } else {
                return maxHeap.peek();
            }
        }
    }
}
