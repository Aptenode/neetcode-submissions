class Solution {


/*

target = 10, position = [4,1,0,7], speed = [2,2,1,1]

[0,1,4,7]


target - postion[i] / speed[]

[3,4.5,10]

[{4,2}{1,2}{0,1}{7,1}]


time: O(nlogn) 
space: O(n)



*/


/*
	[0,1,4,7]
             ^
         0 1 2 3

	[{4,2}{1,2}{0,1}{7,1}]

[3]

*/

public int carFleet(int target, int[] position, int[] speed) {
	Map<Integer, Integer> carsInfo = this.initCarsInformations(position, speed);

	Arrays.sort(position);
	Stack<Double> fleets = new Stack<>();

	for(int i = position.length - 1; i >= 0; i--) {
		int currentPosition = position[i];
		int currentSpeed = carsInfo.get(currentPosition);
		
		double timeToReachTarget = (double) (target - currentPosition) / currentSpeed;

		if(fleets.isEmpty() || fleets.peek() < timeToReachTarget) {
			fleets.add(timeToReachTarget);	
		}
	}

	return fleets.size();

}

private Map<Integer, Integer> initCarsInformations(int[] position, int[] speed) {
	Map<Integer, Integer> carsInfo = new HashMap<>();

	for(int i = 0; i < position.length; i++) {
		carsInfo.put(position[i], speed[i]);
	}

	return carsInfo;
}

}
