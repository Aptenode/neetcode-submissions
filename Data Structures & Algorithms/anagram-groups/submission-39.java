class Solution {

/*     
    time: O(n)
    space: O(n)


 ["act","pots","tops","cat","stop","hat"]
                 ^
   
[{"101...1...0",(act)},{"000..1.11...0",(tops, post)}]



*/

public List<List<String>> groupAnagrams(String[] strs) {
	Map<String, List<String>> map = new HashMap<>();
    

	for(String str: strs) {
		String key = getFrequencies(str);
		map.putIfAbsent(key, new ArrayList<>());
		map.get(key).add(str);
	}


	return new ArrayList<>(map.values());

}

/*
act
^
[A,0,0.....]

*/

private String getFrequencies(String str) {
	int[] frequencies = new int[26];
	
	for(char c : str.toCharArray()) {
		frequencies[c - 'a']++;
	}

	return Arrays.toString(frequencies);
}

}
