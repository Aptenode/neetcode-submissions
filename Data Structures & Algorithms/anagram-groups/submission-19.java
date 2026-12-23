class Solution {
public List<List<String>> groupAnagrams(String[] strs) {
	Map<String, List<String>> storage = new HashMap<>();

    //"act","pots","tops","cat","stop","hat"
    for (String str : strs) {
        String keyString = this.getKeyAnagram(str);
        storage.putIfAbsent(keyString, new ArrayList());
        storage.get(keyString).add(str);
    }


    return new ArrayList(storage.values());
}

private String getKeyAnagram(String str) {
    //act
    int[] storage = new int[26];
    
    for(char c : str.toCharArray()) {
        storage[c - 'a']++;
    }
    return Arrays.toString(storage);
}

}
