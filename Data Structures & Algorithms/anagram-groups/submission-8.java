class Solution {

    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null) {
            throw new IllegalArgumentException("The input can't be null");
        }

	Map <String, List<String>> store = new HashMap<>();

	for(String value: strs) {
		int[] keyArray = new int[26];
		for(char c : value.toCharArray()) {
			keyArray[c - 'a']++;
		}
		String key = Arrays.toString(keyArray);
		store.putIfAbsent(key, new ArrayList());
		store.get(key).add(value);
	}

	return new ArrayList(store.values());
}		
}
