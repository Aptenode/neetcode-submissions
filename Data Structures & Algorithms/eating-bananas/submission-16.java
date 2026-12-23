class Solution {
public int minEatingSpeed(int[] piles, int h) {

	int highestPile = this.getHighestPile(piles);
	
	// 1 4 3 2,  h = 9, highestPile = 4
	// 1 4 3 2  h = 9
	// 1  2  3  4
	// LKR     

	int left = 1;
	int right = highestPile;
	int k = 0;
	int record = highestPile;
	while(left <= right) {
		k = (right - left) / 2 + left;
	
		if (this.canEatAllBanana(piles, h, k)) {
			right = k - 1;
			record = k;
		} else {
			left = k + 1;
		}
	}	
	return record;
}


private int getHighestPile(int[] piles) {
	
	int highest = 1;
	for(int pile: piles) {
		highest = Math.max(pile, highest);
	}
	
	return highest;
}


private boolean canEatAllBanana(int[] piles, int h, int k) {

	int counter = 0;
	
	// 1 4 3 2  h = 9, k = 1
	//       I
	//counter = 7;
	for(int pile: piles) {
		int timeToEatPile = (int)Math.ceil((double)pile / k);
		counter = counter + timeToEatPile;

		if (counter > h) {
			return false;
		}	

	}

	return true;
}
}
