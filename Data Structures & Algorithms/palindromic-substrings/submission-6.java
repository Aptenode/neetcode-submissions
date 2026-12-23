class Solution {

/*
I'm instantly thinking of doing it with two pointer. First using a loop to defined the start point, and a second to make move our pointers from the start point the left poiter to the left the other one the right. if at each lap the values behind the pointers are the same, I'going to increase a counter and continue the process...

time: O(n^2), where n is the number of element that we are going two process with nested loop.
space: O(1) we are going to use only primitive value so it's fix.


*/



public int countSubstrings(String s) {
	if(s.length() == 1) {
		return 1;
	}
	int counter = 0;

	for(int i = 0; i < s.length(); i++) {
		counter += this.countNbPalindromes(s, i, i);
		counter += this.countNbPalindromes(s, i, i + 1);
	}
	
	return counter;
}

/*
a  a  a
      ^
      L R
0  1  2

counter=6
*/


private int countNbPalindromes(String s, int left, int right) {
	int counter = 0;

	while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
		counter++;
		left--;
		right++;
	}

	return counter;
}

}











