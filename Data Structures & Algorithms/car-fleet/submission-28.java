class Solution {

/*     
    time: O(nlogn)
    space: O(n)


target = 10, position = [0,1,4,7]
                         i 
                         0 1 2 3
                         
speeMap=[{4,2}{1,2}{0,1}{7,1}]

stack=[3,4.5]

*/

public int carFleet(int target, int[] position, int[] speed) {
	Map<Integer,Integer> speeMap = initSpeeMap(position, speed);
	Stack<Double> nbFleet = new Stack<>();

	Arrays.sort(position);
	
	for(int i = position.length - 1; i >= 0; i--) {
		int currentPosition = position[i];
		int currentSpeed = speeMap.get(currentPosition);
		double timeToReachTarget = ((double)(target - currentPosition) / currentSpeed);
		if(nbFleet.isEmpty() || timeToReachTarget > nbFleet.peek()) {
			nbFleet.add(timeToReachTarget);
		}
	}

	return nbFleet.size();
}


/*
[4,1,0,7], 
[2,2,1,1]

map=[{4,2}{1,2}{0,1}{7,1}]

*/
private Map<Integer,Integer> initSpeeMap(int[] position, int[] speed) {
	Map<Integer,Integer> map = new HashMap<>();

	for(int i = 0; i < position.length; i++) {
		map.put(position[i], speed[i]);
	}

	return map;
}

}
