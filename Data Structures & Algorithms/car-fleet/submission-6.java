class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        if (position.length != speed.length) {
            return 0;
        }
        Map<Integer, Integer> carsInfo = new HashMap<>();
        Stack<Double> stack = new Stack<>();

        for(int i = 0; i < position.length; i++) {
            carsInfo.put(position[i], speed[i]);
        }

        Arrays.sort(position);

        for(int i =  position.length - 1; i >= 0; i--) {
            int currentPosition = position[i];
            int currentSpeed = carsInfo.get(currentPosition);
            double time = (double)(target - currentPosition) / currentSpeed;
            
            if (stack.isEmpty() || (!stack.isEmpty() && time > stack.peek())) {
                stack.push(time);
            }
        }
        return stack.size();
    }
}
