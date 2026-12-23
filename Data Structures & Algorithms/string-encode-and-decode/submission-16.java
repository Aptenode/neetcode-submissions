class Solution {

private final static String SEPARATOR = "#";

public String encode(List<String> strs) {
	
	StringBuilder builder = new StringBuilder();
	
	for(String str: strs) {
		builder.append(str.length());
		builder.append(SEPARATOR);
		builder.append(str);
	}

	return builder.toString();
}

// "5#Hello5#World"


public List<String> decode(String str) {

	int i = 0;
	
	List<String> result = new ArrayList<>();
	//5 # H e l l o 5 # W o r l d
	//              i
	//j = 8
	//0 1 2 3 4 5 6 7 8 9 10 11
	//length = 5
	while (i < str.length()) {
		int j = str.indexOf(SEPARATOR, i);
		int length = Integer.valueOf(str.substring(i, j));
		String chunck = str.substring(j + 1, j + length + 1);
		result.add(chunck);
		i = j + length + 1;
	}

	return result;
}
}