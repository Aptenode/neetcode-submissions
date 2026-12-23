class Solution {


    // Pattern sliding window or two pointer
    // Time complexity : O(n)
    // Space complexity : O(1)
    public int lengthOfLongestSubstring(String s) {
        if (s == null) {
            return 0;
        }

        int left = 0;
        int right = 0;
        HashSet<Character> storeDoublon = new HashSet<>();
        int maxLength = 0;
// "pwwkew"
        while (right < s.length()) {
            char currentValue = s.charAt(right);
            while (storeDoublon.contains(currentValue)) {
                storeDoublon.remove(s.charAt(left));
                left++;
            }

            storeDoublon.add(currentValue);

            if (right - left + 1 > maxLength) {
                maxLength = right - left + 1;
            }
            right++;
        }
        return maxLength;
    }
}
