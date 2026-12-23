class Solution {
public int carFleet(int target, int[] position, int[] speed) {
	

	//target = 10, position = [4,1,0,7], speed = [2,2,1,1]
	Map<Integer, Integer> carsInfo = this.instanciateCarsInfo(position,speed);
	//carInfos{4,2}{1,2}{0,1}{7,1}
	Stack<Double> fleetSpeed = new Stack<>();

		
	Arrays.sort(position);

	//position = [0,1,4,7]	
	//carInfos{4,2}{1,2}{0,1}{7,1}
	//0 1 4 7
	//^
	//0 1 2 3
	//carPos=7 //carSpeed=1 //timeToRT
	//[10,4.5,3]
	for(int i = position.length - 1; i >= 0; i--) {
		int carPosition =  position[i];
		int carSpeed = carsInfo.get(carPosition);
		double timeToReachTarget = (double)(target - carPosition) / carSpeed;
		if (fleetSpeed.isEmpty() || timeToReachTarget > fleetSpeed.peek()) {
			fleetSpeed.push(timeToReachTarget);
		}		
	}


	return fleetSpeed.size();

}

private Map<Integer, Integer> instanciateCarsInfo(int[] position, int[] speed) {

	Map<Integer, Integer> carsInfo = new HashMap<>();


	for (int i = 0; i < position.length; i++) {
		carsInfo.put(position[i], speed[i]);
	}

	return carsInfo;
}

}
