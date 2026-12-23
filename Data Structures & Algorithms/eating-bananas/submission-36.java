class Solution {

/*

I'm thinking of using dichotomic search. So i'm gonna use pointers.
First i have to find the range, and so i'm going to take the heighest pile of banana as limit of the range. lets say that at least need to consumer heighest pile of banana per hour to finish all the bananas.

I'm going to run through all the pile first and get the highest value.

And so with dichotomic search i'm going to find with three pointers left and right and mid the nb minimum bananas required in h time. After choosing by default the middle of the range i'm gonna try to run through all the piles and consume the nb of bananes. If we are going to take more hours that allowed i'm gonna move the left pointer to mid + 1 and move mid to right - left / 2 + left; (set to the middle of the left over range). Same if we are succed we are going to try to find a new record by Moving right to mid - 1;
So the main loop is going to stop when left isn't < right meaning we narrow enough and find the record.

time: O(n  log m) where n is the number of piles and m the highest pile of banana.
space: O(1) we are going to use only primitive variable so it's fixe



*/

/*
	[1,4,3,2], h = 9

  1  2  3  4
        LM RL
 
highestPile=4
record=4

*/

public int minEatingSpeed(int[] piles, int h) {
	int highestPile = this.findHighestPile(piles);
	
	int record = highestPile;	

	int left = 1;
	int right = highestPile;
	int mid = highestPile;
	

	while(left <= right) {
		mid = (right - left) / 2 + left;
	
		if(this.canEatAllBananas(piles, h, mid)) {
			right = mid - 1;
			record = Math.min(record, mid);
		} else {
			left = mid + 1;
		}

	}
	return record;
}

/*
	[1,4,3,2], h = 9 nbBananas = 3
               ^
couter= 5
 

*/

private boolean canEatAllBananas(int[] piles, int h, int nbBananas) {
	
	int counter = 0;

	for(int pile : piles) {
		counter += (int) Math.ceil((double)pile / nbBananas);
		if(counter > h) {
			return false;
		}
	}

	return true;
}

/*
	[1,4,3,2]
               ^
 
highestPile=4

*/

private int findHighestPile(int[] piles) {

	int highestPile = 0;

	for(int pile: piles) {
		highestPile = Math.max(highestPile, pile);		
	}

	return highestPile;
}

}
