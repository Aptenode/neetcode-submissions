class Solution {

/*
I'm thinking of using an dichotomique research using the value of the heighest pile. So first, i'm going to get the heighest pile. I have now to use two pointer, to run from 1 to the highest value. From this range we use an middle pointer and make it move if we are able to eat all the bananas in the h hours. To eat on pile i'm going to divide the value of the pile by the number of bananas that i selected (range 1 from highest pile's value) and so i'm going to round off. And so if it's possible to eat the amount of bananas in the h hours, i'm going to find a new record, if i'm not, i'm gonna try to increase the number of banana that i can eat.

time: O(nlogn), n is the number of pile, first i have to get the highest pile of the input O(n). after i have to run through the range in a dichotomique way so O(logn) and for each amount of banana i need to run through all the piles value again so O(n), so O(n)+O(nlogn) => O(nlogn)
space: O(1), I'm only going to use primitives variables.

*/


/*

25,10,23,4

highest=25;

1  2  3  4  5  6  7  8  9 10  11  12  13  14  15  16  17  18  19  20  21  22  23  24  25 
LM                                     M                                               R
0  1  2  3 ...

1

record = 25;
*/

public int minEatingSpeed(int[] piles, int h) {
	int highestPile = this.getHighestPileValue(piles);

	int left = 1;
	int right = highestPile;
	int mid = left;
	int record = highestPile;

	//check the = condition during dryrun
	while(left <= right) {
		mid = (right - left) / 2 + left;

		if(canEatAllBanana(piles, h, mid)) {
			//try with less bananas
			record = Math.min(record, mid);
			right = mid - 1;
		} else {
			//no choice try with more bananas
			left = mid + 1;
		}
		
	}


	return record;
}

/*
25,10,23,4
h=4
banana=13

*/

private boolean canEatAllBanana(int[] piles, int nbHours, int nbBananas) {
	int counter = 0;

	for(int pile : piles) {
		double timeToConsumePile = Math.ceil((double) pile / nbBananas);
		counter += timeToConsumePile;
		if(counter > nbHours) {
			return false;
		}
	}

	return true;
}


private int getHighestPileValue(int[] piles) {
	int record = 1;
	for(int pile: piles) {
		record = Math.max(record, pile);
	}
	return record;
}

}