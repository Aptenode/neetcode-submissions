class Solution {
    private final static char SEPARATOR = '#'; 


    // Time Complexity: 0(n) linear
    // Space Complexity: 0(n) linear
    public String encode(List<String> strs) {
        if (strs == null) {
            throw new IllegalArgumentException("The input can't be null");
        }
        StringBuilder res = new StringBuilder();
        for(String s: strs) {
            res.append(s.length());
            res.append(SEPARATOR);
            res.append(s);
        }
        return res.toString();
    }

    // Time Complexity: O(n) linear
    // Space Complexity: O(n) linear, storing in a list of string
    public List<String> decode(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The input can't be null");
        }
        List<String> res = new ArrayList();
        int i = 0;

        while(i < str.length()) {
            int j = str.indexOf('#', i);
            int length = Integer.valueOf(str.substring(i, j));
            String word = str.substring(j + 1, j + 1 + length);
            res.add(word);
            i = j + 1 + length;
        }
       return res;
    }
}
