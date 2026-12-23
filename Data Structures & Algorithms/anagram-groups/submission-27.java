class Solution {


//time: O(n) where each element n of the input is ran only one time
//space: O(n) where each element n of the input is going to be stored in the map
public List<List<String>> groupAnagrams(String[] strs) {
	Map<String, List<String>> storage = new HashMap<>();

	//["act","pots","tops","cat","stop","hat"]
	//   ^
	//[(1,0,1,0..1,0, )]
	
	for(String str: strs) {
		String key = this.getKeyFromStr(str);
		storage.putIfAbsent(key, new ArrayList<>());
		storage.get(key).add(str);		
	}

	return new ArrayList<>(storage.values());
}


//act
//  ^
//[1,0,1,0..1,0]
private String getKeyFromStr(String str) {
	int[] dictonary = new int[26];

	for(char c : str.toCharArray()) {
		dictonary[c - 'a']++;
	}


	return Arrays.toString(dictonary);
}

}
