class Solution {

/*

I'm thinking od using dichotomic research. I'm going to take the highest pile. And create a range between 1 and the highest pile. I'm going to use 2 pointers, And use a third, mid. Mid corresponding to the k value, the number of banana that koko is eating by hour. So if it's possible to eat all the pile in the h hours, i'm going to store the record of k bananas and try to find a new record so to move the right pointer at mid - 1. If it's not possible i'm gonna try to eat more banana and so move the left to mid + 1. and so by this logic we are going to be able to find the minimum number of banana required to eat all stack in h hours.

time: O(n*logn), where n is the number of stack. I'm first going to run through them to get the higest pile O(n). by using pointer i'm going to run through the range between 1 and the highest pile this opération cost log(n), and for each lap, i'm gonna run through all the stack one more time. so i'm thinking of Something in O(n*logn).

space: O(1), we are to use only primitive variable so it's fixe


*/



/*
[1,4,3,2]

1   2 3 4
LMR

highest=4
nbBananas=2
record=2
*/


public int minEatingSpeed(int[] piles, int h) {
	int highestPile = this.getHighestPile(piles);

	int left = 1;
	int right = highestPile;
	int nbBananas = left;
	int record = highestPile;
	
	//check the equality
	while(left <= right) {
		nbBananas = (right - left) / 2 + left;
		if(canKokoEatAllBananas(piles, h, nbBananas)) {
			record = Math.min(record, nbBananas);
			right = nbBananas - 1;
		} else {
			left = nbBananas + 1;
		}
	}

	return record;
}


/*

[1,4,3,2]
       ^
h=9
nbBananas=2
counter=6

*/

private boolean canKokoEatAllBananas(int[] piles, int h, int nbBananas) {
	int counter = 0;

	for(int pile: piles) {
		counter += (int) Math.ceil((double) pile / nbBananas);

		if(counter > h) {
			return false;
		}
	}

	return true;
}

private int getHighestPile(int[] piles) {
	int highestPile = piles[0];

	for(int pile: piles) {
		highestPile = Math.max(highestPile, pile);
	}

	return highestPile;
}

}



















