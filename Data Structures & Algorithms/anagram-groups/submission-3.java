class Solution {

    public List<List<String>> groupAnagrams(String[] strs) {

        if (strs == null) {
            throw new IllegalArgumentException("The input can't be null");
        }


        Map<String, List<String>> storage = new HashMap<>();
        
        for (String value : strs) {
            char[] converted = value.toCharArray();
            Arrays.sort(converted);
            String key = new String(converted);
            if (!storage.containsKey(key)) {
                storage.put(key, new ArrayList());
            }
            storage.get(key).add(value);
        }

	    return new ArrayList(storage.values());
    }
}
