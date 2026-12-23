class Solution {
public int minEatingSpeed(int[] piles, int h) {

	int highestPile = this.getHighestPile(piles);


	int left = 1;
	int right = highestPile;
	int mid = 1;
	int record = highestPile;

	// 3  6  7  11  , h = 8 // highestPile=11 // record=6
	// 1  2  3  4  5  6  7  8  9 10 11
	// L              M             R

	while(left <= right) {
		mid = (right - left) / 2 + left;

		if (this.kokoCanEatAllBanana(piles, h, mid)) {
			record = Math.min(record, mid);
			right = mid - 1;
		} else {
            left = mid + 1;
		}
	}

	return record;

}

//  3  6  7  11   , h = 8 // nbBananas=6
//            ^
//nbHoursNeeded=6
private boolean kokoCanEatAllBanana(int[] piles, int h, int nbBananas) {
	
	int nbHoursNeeded = 0;
	for(int pile: piles) {
		nbHoursNeeded =  nbHoursNeeded + ((int)Math.ceil((double)pile / nbBananas));
		if (nbHoursNeeded > h) {
			return false;
		}
	}

	return true;
}

	// [1,4,3,2], h = 9

private int getHighestPile(int[] piles) {
	int highestPile = 1;

	for(int pile: piles) {
		highestPile = Math.max(highestPile, pile);
	}
	return highestPile;
}
}
