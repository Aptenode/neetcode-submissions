class Solution {

/*


I'm thinking of using only one pointer, and so each time i try to get a new record for buying, and so at the same time i'm using the value at the same index, to see i have already bought Something (so not possible for the first value) and save the record in term of profit.

10,1,5,6,7,1
^

paid 1
sell 6


time: O(n) where n is the length of the input, i'm going to run through all the array once.
space: O(1) i'm only going to use primitive values.


*/


/*

10,1,5,6,7,1
       ^

lowestPurchase 1
maxProfit 4
currentProfit 4
*/

public int maxProfit(int[] prices) {
	
	int lowestPurchase = Integer.MAX_VALUE;
	int maxProfit = 0;
	
	//tradeoff i could I have use pointers with index, but i think it's more maintenable even if it's more memory consuming
	for(int price: prices) {
		int currentProfit = price - lowestPurchase;
		if(currentProfit > maxProfit) {
			maxProfit = currentProfit;
		}
		lowestPurchase = Math.min(lowestPurchase, price);
	}

	return maxProfit;
}
}