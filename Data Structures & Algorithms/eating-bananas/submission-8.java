class Solution {
public int minEatingSpeed(int[] piles, int h) {
	//25,10,23,4  //h=4

    Arrays.sort(piles);
	
	//4,10,23,25  //h=4	
		
	//25
	int highestPile = piles[piles.length - 1];
	int left = 1;
	//25
	int right = highestPile;
	int k = 0;
	//25
	int minBananasRecordToEatAllPiles = highestPile;



	//4,10,23,25  //h=4	
	//1  2  3  4  5  6  7  8  9  10 11  12  13  14  15  16  17  18  19  20  21  22  23  24  25
	//                                           L                   K                       R
	//
	while (left <= right) {
		k = (right - left) / 2 + left;
		if (this.canEatAllBananaAtTime(piles, h, k)) {
			right = k - 1;
			minBananasRecordToEatAllPiles = k;
		} else {
			left = k + 1;
		}
	}

	return minBananasRecordToEatAllPiles;

}

private boolean canEatAllBananaAtTime(int[] piles, int h, int k) {

	int currentTimeToEat = 0;

	//4,10,23,25 //h=4 //k=13
	//4,10,23,25
	//      I      
	//currentTimeToEat= 6

	for (int pile : piles) {
		currentTimeToEat = currentTimeToEat + (int)Math.ceil((double) pile / k);
		if (currentTimeToEat > h) {
			return false;
		}
	
	}

	return true;

}
}
