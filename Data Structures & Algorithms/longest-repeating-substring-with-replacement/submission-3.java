class Solution {
    public int characterReplacement(String s, int k) {
        if (s.length() < 2) {
            return 1;
        }

        int[] counter = new int[26];
        int maxFrequency = 0;
        int left = 0;
        int res = 0; 
        //k = 2
        //ABBA => 4
        //AABABBA => 5
        for(int right = 0; right < s.length(); right++) {
            counter[s.charAt(right) - 'A']++;
            maxFrequency = Math.max(maxFrequency, counter[s.charAt(right) - 'A']);
            // (right - left + 1) - maxFrequency <= k;
            while((right - left + 1) - maxFrequency > k) {
                counter[s.charAt(left) - 'A']--;
                left++;
            }
            
            res = Math.max(res, right - left + 1);
        }
        return res;
    }
}
