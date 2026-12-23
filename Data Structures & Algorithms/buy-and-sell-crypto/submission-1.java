class Solution {

    public int maxProfit(int[] prices) {
	if (prices.length < 2) {
		return 0;
	}


	int maxProfit = 0;
	int bestBuying = Integer.MAX_VALUE;

	//10,1,5,6,7,1
	//10,8,7,5,2
	for (int value : prices) {
		if (value <= bestBuying) {
			bestBuying = value;
		} else {
			int currentProfit = value - bestBuying;
			if (currentProfit > maxProfit) {
				maxProfit = currentProfit;
			}
		}
	}
	return maxProfit;
}
}
