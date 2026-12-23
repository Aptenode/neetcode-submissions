class Solution {
/*     
    time: O(n)
    space: O(n)

    "Hello","World"
        ^
    "5#Hello5#World"



*/
    private final char SEPARATOR = '#';
    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();
        for(String str: strs) {
            builder.append(str.length());
            builder.append(SEPARATOR);
            builder.append(str);
        }

        return builder.toString();
    }
/*     
    time: O(n)
    space: O(n)

    5 # H e l l o 5 # W  o  r  l  d
    i
    0 1 2 3 4 5 6 7 8 9 10 11 12 13

separator=8
length=5

["H e l l o", "World"]

*/
    public List<String> decode(String str) {
	List<String> result = new ArrayList<>();
	int i = 0;

	while(i < str.length()) {
		int separator = str.indexOf(SEPARATOR, i);
		String rawLength = str.substring(i, separator);
		int length = Integer.parseInt(rawLength);
		String word = str.substring(separator + 1, separator + 1 + length);
		i = separator + 1 + length;	
	
		result.add(word);
	}

	return result;
    }
}














