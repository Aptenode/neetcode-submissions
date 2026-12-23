class Solution {
public int minEatingSpeed(int[] piles, int h) {
	Arrays.sort(piles);

	int heightestPile = piles[piles.length - 1];
	int left = 1;
	int right = heightestPile;
	int k = heightestPile;
	int minTimeToConsumePiles = heightestPile;

	//[1,2,3,4], h = 9
	//1  2  3  4
	//L  K     R
	//0  1  2  3


	while(left <= right) {
		k = (right - left) / 2 + left;
		if (this.canEatAllBananaAtTime(piles, h, k)) {
			right = k - 1;
			minTimeToConsumePiles = k;	
		} else {
			left = k + 1;
		}
	}

	return minTimeToConsumePiles;

}

private boolean canEatAllBananaAtTime(int[] piles, int h, int k) {
	int currentTime = 0;
	for(int pile : piles) {
		currentTime = currentTime + (int) Math.ceil((double) pile / k);
		if (currentTime > h) {
			return false;
		}
	}
	return true;
}
}
