class Solution {
/*

 target = 10, position = [4,1,0,7], speed = [2,2,1,1]

time to reach target = (target - position) / speed => 
(10 - 4) / 2 => 6 / 2 => 3

I have to sort the position to start by the guy closer to the target. And using a Stack to know if the last fleet join the first.
I'm gonna using a stack and a map.

time: O(nlogn) where n is the number of element of input array, and i have to run through both array once so O(n), and i have to sort the array so in better case it's O(nlogn) so O(n) + O(nlogn) => O(nlogn)
space: O(n), i'm gonna use a map to store the association of position and speed O(n) and a stack that is going to store in worst case n fleet.

*/


/*

target = 10, position = [4,1,0,7], speed = [2,2,1,1]

[{4,2},{1,2},{0,1},{7,1}]
                      1


[0,1,4,7] I want to start by the closest car to the target
 ^
currentPosition = 7
currentSpeed = 1
timeToReachTarget= 10 - 0 => 10 / 2 => 5
fleet [5,4.5,3]

*/

public int carFleet(int target, int[] position, int[] speed) {
	Map<Integer, Integer> carsInfo = this.savePositionSpeedAssociation(position, speed);
	Stack<Double> fleet = new Stack<>();
	Arrays.sort(position);

	for(int i = position.length - 1; i >= 0; i--) {
		int currentPosition = position[i];
		int currentSpeed = carsInfo.get(currentPosition);
		double timeToReachTarget = ((double)(target - currentPosition) / currentSpeed);
		if(fleet.isEmpty() || timeToReachTarget > fleet.peek()) {
			fleet.push(timeToReachTarget);
		}
	}

	return fleet.size();
}




/*

[4,1,0,7] 
[2,2,1,1]

[{4,2},{1,2},{0,1},{7,1}]



*/

private Map<Integer, Integer> savePositionSpeedAssociation(int[] position, int[] speed) {	
	Map<Integer, Integer> carsInfo = new HashMap<>();

	for(int i = 0; i < position.length; i++) {
		carsInfo.put(position[i], speed[i]);
	}
	
	return carsInfo;
}


}
