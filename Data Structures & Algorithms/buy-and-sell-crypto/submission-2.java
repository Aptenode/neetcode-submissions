class Solution {
public int maxProfit(int[] prices) {

	int bestBuyingPrice = Integer.MAX_VALUE;
	int bestProfit = 0;

	//10 1 5 6 7 1
	//           I
	//bestBuyingPrice=1 //bestProfit=6
	
	for(int currentPrice : prices) {
		if (Math.min(currentPrice, bestBuyingPrice) == currentPrice) {
			bestBuyingPrice = currentPrice;
		} else {
			int currentProfit = currentPrice - bestBuyingPrice;
			bestProfit = Math.max(bestProfit, currentProfit);
		}
	}
	
	return bestProfit;
}
}
