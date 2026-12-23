class MedianFinder {

	PriorityQueue<Integer> min = new PriorityQueue<>();
	PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());


public MedianFinder() {
}


// 1 3 2
//
//min=[3]
//max=[12]

public void addNum(int num) {
	if (!min.isEmpty() && num < min.peek()) {
		max.add(num);
	} else {
		min.add(num);
	}

	if(min.size() > max.size() + 1 || max.size() > min.size() + 1) {
		if(min.size() > max.size()) {
			max.add(min.poll());
		} else {
			min.add(max.poll());
		}
	}
}

// 1 3 2
//
//min=[3]
//max=[12]

public double findMedian() {
	if ((min.size() + max.size()) % 2 > 0) {
		if (min.size() > max.size()) {
			return min.peek();
		} else {
			return max.peek();
		}
	} else {
		return (double)(min.peek() + max.peek()) / 2;
	}
}
}