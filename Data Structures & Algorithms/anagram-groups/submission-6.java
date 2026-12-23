class Solution {

    public List<List<String>> groupAnagrams(String[] strs) {

        if (strs == null) {
            throw new IllegalArgumentException("The input can't be null");
        }

        Map<String, List<String>> storage = new HashMap<>();
        
        for (String value : strs) {
            int[] count = new int[26];
            for (char c : value.toCharArray()) {
                count[c - 'a']++;
            }

            String key = Arrays.toString(count);
            storage.putIfAbsent(key, new ArrayList());
            storage.get(key).add(value);
        }

	    return new ArrayList(storage.values());
    }
}
