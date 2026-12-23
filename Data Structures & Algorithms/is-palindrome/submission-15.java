class Solution {

/*


time: O(n)
space: O(1)
*/


/*


     Was it a car or a cat I saw?
         L                 R
 



*/

public boolean isPalindrome(String s) {

	int left = 0;
	int right = s.length() - 1;

	while(left <= right) {
		
		if(!Character.isLetterOrDigit(s.charAt(right))) {
			right--;
            continue;
		}

		if(!Character.isLetterOrDigit(s.charAt(left))) {
            
			left++;
            continue;
		}
		
		char lChar = s.charAt(left);
		char rChar = s.charAt(right);		

		if(Character.toLowerCase(lChar) != Character.toLowerCase(rChar)) {
			return false;
		}

		left++;
		right--;
	}


	return true;
}
}
