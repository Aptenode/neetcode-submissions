class Solution {
/*     
    time: O(n)
    space: O(1)

    "Was it a car or a cat I saw?"
         L                 R
*/
public boolean isPalindrome(String s) {
    int left = 0;
    int right = s.length() - 1;

    while(left <= right) {
        char cRight = s.charAt(right);
        char cLeft = s.charAt(left);
        
        if(!Character.isLetterOrDigit(cRight)) {
            right--;
            continue;
        }
        
        if(!Character.isLetterOrDigit(cLeft)) {
            left++;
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
