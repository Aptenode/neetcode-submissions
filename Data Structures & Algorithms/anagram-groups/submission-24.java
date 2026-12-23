class Solution {
public List<List<String>> groupAnagrams(String[] strs) {

	Map<String, List<String>> storage = new HashMap<>();
	//"act","pots","tops","cat","stop","hat"
	for(String str: strs) {
		String keyAnagram = this.getKeyAnagram(str);
		storage.putIfAbsent(keyAnagram, new ArrayList());
		storage.get(keyAnagram).add(str);
	}


	return new ArrayList(storage.values());
}


private String getKeyAnagram(String str) {

	int[] checker = new int[26];

	for(char c: str.toCharArray()) {
		checker[c -'a']++;
	}
	return Arrays.toString(checker);
}



















}
