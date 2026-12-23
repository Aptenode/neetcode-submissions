class Solution {
    public boolean isAnagram(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        
        int[] storage = new int[26];


        for(int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);
            storage[sChar - 'a']++;
            storage[tChar - 'a']--;
        }

        for(int value : storage) {
            if (value != 0) {
                return false;
            }
        }

        return true;

    }
}
