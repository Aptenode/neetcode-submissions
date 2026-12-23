class MedianFinder {

    private PriorityQueue<Integer> minHeap;
    private PriorityQueue<Integer> maxHeap;

    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    }

    //1 2 3
    //    ^
    //minHeap= 2
    //maxHeap= 1  
    
    public void addNum(int num) {
        if (!minHeap.isEmpty() && num < minHeap.peek()) {
            maxHeap.add(num);
        } else {
            minHeap.add(num);
        }

        if (maxHeap.size() > (minHeap.size() + 1) || minHeap.size() > (maxHeap.size() + 1)) {
            if (maxHeap.size() > minHeap.size()) {
                minHeap.add(maxHeap.poll());
            } else {
                maxHeap.add(minHeap.poll());
            }
        }
    }

    
    //1 2 3
    //          
    //minHeap= 4 4 6
    //maxHeap= 1 2 3  
    
    public double findMedian() {
        int minHeapSize = minHeap.size();
        int maxHeapSize = maxHeap.size();
        double result = 0; 
        if ((minHeapSize + maxHeapSize) % 2 > 0) {
            int max = Math.max(minHeapSize, maxHeapSize);
            if (max == minHeapSize) {
                result = (double) minHeap.peek();
            } else {
                result = (double) maxHeap.peek();
            }
        } else {
            result =  ((double)(minHeap.peek() + maxHeap.peek()) / 2);
        }

        return result;
    }
}
