class Solution {


/*

time: O(n)
space: O(1)


10,8,7,5,2
     ^
 0 1 2 4 5 6 

profit=

bestProfit=0
bestPurchase=7
*/

public int maxProfit(int[] prices) {
	
	int bestProfit = 0;
	int bestPurchase = prices[0];
	    
	for(int i = 1; i < prices.length; i++) {
		int current = prices[i];
		int profit = current - bestPurchase;
		if(profit > bestProfit) {
			bestProfit  = profit;
		} else {
			bestPurchase = Math.min(bestPurchase, current);
		}
	}

	return bestProfit;
}
}
