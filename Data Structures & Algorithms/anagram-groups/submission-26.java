class Solution {
public List<List<String>> groupAnagrams(String[] strs) {

	Map<String, List<String>> storage = new HashMap<>();
	
	//["act","pots","tops","cat","stop","hat"]
	//                                   I
	//{101....100...:(act, cat)}, {000..1.110...:(pots, tops, stop)}, ..
		
	for(String str : strs) {
		String keyAnagram = this.getKeyAnagram(str);
		storage.putIfAbsent(keyAnagram, new ArrayList());
		storage.get(keyAnagram).add(str);
	}
	
	return new ArrayList(storage.values());
}


private String getKeyAnagram(String str) {
	int[] dictionary = new int[26];

	//act
	//  i
	//{a:1},{b:0},{c:1},...

	for(char c: str.toCharArray()) {
		dictionary[c - 'a']++;
	}
	//"101....100..."
	return Arrays.toString(dictionary);
}



















}
