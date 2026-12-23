class Solution {

public List<List<String>> groupAnagrams(String[] strs) {
	
	Map<String, List<String>> storage = new HashMap<>(); 

	List<List<String>> result = new ArrayList();

	//["act","pots","tops","cat","stop","hat"]

	for (String element : strs) {
		String anagramKey = this.getKeyFromString(element);
		storage.putIfAbsent(anagramKey, new ArrayList());
        storage.get(anagramKey).add(element);
	}
	
   	return new ArrayList(storage.values());
}

private String getKeyFromString(String str) {
	int[] storage = new int[26];
	for (char c: str.toCharArray()) {
		storage[c - 'a']++;
	}
	return Arrays.toString(storage);
}		
}
