class Solution {


/*

[1,4,3,2], h = 9
       ^
4

I'm thinking of using a dicotomich algorithm. So i'm going to get the highest pile to define the range of the dichotomic algo.
so starting to 1 to the max pile it's goign to give me the minmum banana that i'm going to eat / h.
And so i'm going with 3 pointer, to move so i'm going to store the record of the higest amount of banana that i'm able. If i succes i'm going to eat less banana next try so move the pointer mid to the left, and so try to challenge my previous record. If it's not succed the first time, i can beat the previous try so i have to accept to eat more banana.


time: O(n) where n is the number of pile, so i'm going to get the higest pil, after that i'm mouving with my pointers on the defined range, and for each try i'm going to run through all the input again, and the try is defined by dichotomic so log n, and so O(2nlogn)=>O(nlogn)
space O(n) where n is the number of the highest pile that defined the range of the dichotomic algorith. More high the highest pile is, higer will be my array in memory.

*/



/*

[25,10,23,4], h = 4

highestPile=25
record=25
1 2 3 4 5 6 7 8 9 10 11 12 13 15 16 17 18 19 20 21 22 23 24 25
                              L               M             R



*/
public int minEatingSpeed(int[] piles, int h) {
	int highestPile = this.gethighestPile(piles);

	int record = highestPile;
	int left = 1;
	int right = highestPile;
	int mid = 0;

	while(left <= right) {
		mid = (right - left) / 2 + left;
		if(canKokoEatsAllBanana(piles, h, mid)) {
			record = Math.min(record, mid);
			right = mid - 1;
		} else {
			left = mid + 1;
		}
	} 


	return record;
}

/*

[25,10,23,4], h = 4 nbBananas=13

25,10,23,4
      ^
5
*/
private boolean canKokoEatsAllBanana(int[] piles, int h, int nbBananas) {
	int counter = 0;
	
	for(int i = 0; i < piles.length; i++) {
		int currentPile = piles[i];
		counter += Math.ceil(((double) currentPile / nbBananas));
		if(counter > h) {
			return false;
		}
	
	}
	return true;
}


private int gethighestPile(int [] piles) {
	int record = 0;

	for(int pile : piles) {
		record = Math.max(record, pile);
	}
	return record;
}

}













