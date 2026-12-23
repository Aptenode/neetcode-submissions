class Solution {


/*
Using two pointers and skip non digit or letter caracter

time: O(n) where n is the number of char of the input
space: O(1), we are going to use only primitive variable so it's fix



*/

/*

Waw???
L R
012345...……………………………………………………..
*/


public boolean isPalindrome(String s) {
	if(s.length() == 1) {
		return true;
	}

	int left = 0;
	int right = s.length() - 1;
		
	//check for the equal
	while(left <= right) {
		char cLeft = s.charAt(left);
		char cRight = s.charAt(right);

		if(!Character.isLetterOrDigit(cLeft)) {
			left++;
            continue;
		}
		
		if(!Character.isLetterOrDigit(cRight)) {
			right--;
            continue;
		}

		if(Character.toLowerCase(cLeft) != Character.toLowerCase(cRight)) {
			return false;
		}

		left++;
		right--;		
	}

	return true;
}


}
