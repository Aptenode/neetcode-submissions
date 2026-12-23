class Solution {

public List<List<String>> groupAnagrams(String[] strs) {
	Map<String, List<String>> storage = new HashMap<>();
    //["act","pots","tops","cat","stop","hat"]
	for(String anagram : strs) {
		String anagramKey = this.getKeyAnagramFromString(anagram);
		storage.putIfAbsent(anagramKey, new ArrayList());
		storage.get(anagramKey).add(anagram);
	}
	
	return new ArrayList(storage.values());
}

private String getKeyAnagramFromString(String anagram) {
	int[] checker = new int[26];
    //act
	for (char c: anagram.toCharArray()) {
		checker[c - 'a']++;
	}
	
	return Arrays.toString(checker);
}		
}
