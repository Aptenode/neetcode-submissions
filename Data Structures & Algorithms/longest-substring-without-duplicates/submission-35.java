class Solution {
/*     
    time: O(n)
    space: O(1)

    z  x  y  z  x  y  z
          L     R
    0  1  2  3  4  5  6

    set=[z,x,y]
    max=3
*/
    public int lengthOfLongestSubstring(String s) {
        Set<Character> uniques = new HashSet<>();
        int record = 0; 
        int left = 0;
        for(int right = 0; right < s.length(); right++) {
            char cRight = s.charAt(right);

            while(!uniques.add(cRight)) {
                char cLeft = s.charAt(left);
                uniques.remove(cLeft);
                left++;
            }

            record = Math.max(record, right - left + 1);
        }
        return record;
    }
}
