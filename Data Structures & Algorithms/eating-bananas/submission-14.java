class Solution {
public int minEatingSpeed(int[] piles, int h) {
	//1  4  3  2
	//4
	int highestPile = this.getHighestPile(piles);
	int left = 1;
	////4
	int right = highestPile;
	int record = 0;

	//1  2  3  4
	//L  K     R
	while(left <= right) {
		int k = (right - left) / 2 + left;
		if (canEatAllBananasAtTime(piles, h, k)) {
			record = k;
			right = k - 1;
		} else {
			left = k + 1;
		}
	}

	return record;
}

private int getHighestPile(int[] piles) {
	//1  4  3  2
	//         I
	//record = 4
	int highestPile = 1;
	for(int pile: piles) {
		highestPile = Math.max(highestPile, pile);
	}
	return highestPile;
}

private boolean canEatAllBananasAtTime(int[] piles, int h, int k) {

	int nbHours = 0;
	
	//1  4  3  2
	//         I
	//h=9 //k=3
	
	for(int pile : piles) {
		int hoursToFinishPile = (int)Math.ceil((double) pile / k);
		nbHours = nbHours + hoursToFinishPile;
		if (nbHours > h) {
			return false;
		}
	}
	return true;
}
}
