class Solution {

    // Time Complexity: O(n k log k) where n is the size of input elements. And K the length of eatch element. It is linear but i have to sort n value.
    // Space Complexity: O(n k) where n is the size of input elements. And K the length of eatch element. Not only linear ?
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null) {
            throw new IllegalArgumentException("Bad arguments");
        }

        Map<String, List<String>> store = new HashMap<>();


        for(String value: strs) {
            char[] converted = value.toCharArray();
            Arrays.sort(converted);
            String key = new String(converted);

            if (!store.containsKey(key)) {
                store.put(key, new ArrayList());
            }
            store.get(key).add(value);
        }

        return new ArrayList(store.values());
    }
}
