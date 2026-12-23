class Solution {

/*     
    time: O(n+m)
    space: O(1)

    s=racecar
      ^

      01010100
    t=carrace
    01010100
*/

    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        String sFreq = getFrequenciesAsString(s);
        String tFreq = getFrequenciesAsString(t);

        return sFreq.equals(tFreq);
    }


    /*
    racecar
    ^
    freq=[01010100]
    */
    private String getFrequenciesAsString(String str) {
        int[] frequencies = new int[26];
        for(char c: str.toCharArray()) {
            frequencies[c - 'a']++;
        }
        return Arrays.toString(frequencies);
    }
}
