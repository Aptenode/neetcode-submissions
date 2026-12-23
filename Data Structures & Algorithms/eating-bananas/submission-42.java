class Solution {


/*     
    time: O(hlog(n))
    space: O(1)


[1,4,3,2], h = 9
       ^
h=1
record=2
1  2 
L  M     R

*/


public int minEatingSpeed(int[] piles, int h) {
	int maxPile = this.getMaxPile(piles);

	int left = 1;
	int right = maxPile;
	int record = maxPile;
	
	while(left <= right) {
		int mid = (right - left) / 2 + left;
		if(canEatAllBananas(piles, h, mid)) {
			right = mid - 1;
			record = Math.min(record, mid);
		} else {
			left = mid + 1;
		}
	}

	return record;
}

/*
[1,4,3,2], h = 9 nb=1
       ^

nbHours=1
*/

private boolean canEatAllBananas(int[] piles, int h, int nbBananas) {
	int nbHours = h;
	
	for(int pile: piles) {
		double current = Math.ceil(((double) pile / nbBananas));
		nbHours -= current;
		if(nbHours < 0) {
			return false;
		}
	}

	return true;
}

private int getMaxPile(int[] piles) {
	int maxPile = 1;
	for(int pile: piles) {
		maxPile = Math.max(maxPile, pile);
	}
	return maxPile;
}

}
