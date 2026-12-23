class MedianFinder {

private PriorityQueue<Integer> min = new PriorityQueue<>();
private PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());

public MedianFinder() {
}


//[1,2,3]
//     ^
//min[2,3]
//max[1]

public void addNum(int num) {
	if (!min.isEmpty() && num < min.peek()) {
		max.add(num);
	} else {
		min.add(num);
	}


	if (min.size() > max.size() + 1 ||  max.size() > min.size() + 1) {
		if (min.size() > max.size()) {
			max.add(min.poll());
		} else {
			min.add(max.poll());
		}
	}

}

public double findMedian() {
	if (min.size() == max.size()) {
		return (double)(min.peek() + max.peek()) / 2;
	} else {
		if (min.size() > max.size()) {
			return min.peek();
		} else {
			return max.peek();
		}
	}
}
}