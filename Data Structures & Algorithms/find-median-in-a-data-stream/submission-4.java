class MedianFinder {

PriorityQueue<Integer> min;
PriorityQueue<Integer> max;

public MedianFinder() {
	min = new PriorityQueue<Integer>();
	max = new PriorityQueue<Integer>(Collections.reverseOrder());
}
    

//3,2
//^

//min[3]
//max[1,2]


public void addNum(int num) {
	if (!min.isEmpty() && num < min.peek()) {
		max.add(num);
	} else {
		min.add(num);
	}
	
	if (min.size() > max.size() + 1 || max.size() > min.size() + 1) {
		if (min.size() > max.size()) {
			max.add(min.poll());
		} else {
			min.add(max.poll());	
		}
	}

}

public double findMedian() {
	if ((min.size() + max.size()) % 2 > 0) {
		if (min.size() > max.size()) {
			return min.peek();
		} else {
			return max.peek();
		}
	} else {
		return ((double)(min.peek() + max.peek()) / 2);
	}


}
}