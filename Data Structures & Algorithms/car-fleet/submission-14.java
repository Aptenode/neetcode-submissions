class Solution {
public int carFleet(int target, int[] position, int[] speed) {
	Map<Integer, Integer> carsInfo = new HashMap<>();
	Stack<Double> stack = new Stack<>();

	// target = 10, position = [4,1,0,7], speed = [2,2,1,1]
	// {4,2} {1,2} {0,1} {7,1}
	for(int i = 0; i < position.length; i++) {
		carsInfo.put(position[i], speed[i]);
	}

	// target = 10, position = [0,1,4,7], speed = [1,2,2,1]
	// {4,2} {1,2} {0,1} {7,1}
	Arrays.sort(position);

	//[0,1,4,7]
	// I
	// {4,2} {1,2} {0,1} {7,1}
	// 3 4,5 10

	for(int i = position.length - 1; i >= 0; i--) {
		int currentPosition = position[i];
		int currentSpeed = carsInfo.get(currentPosition);
		double timeToReachTarget = (double)(target - currentPosition) / currentSpeed;
		if (stack.isEmpty() || (!stack.isEmpty() && stack.peek() < timeToReachTarget)) {
			stack.push(timeToReachTarget);
		}		
	}

	return stack.size();
}
}
