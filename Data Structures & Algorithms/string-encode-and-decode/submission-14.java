class Solution {


private final static String SEPARATOR = "#";


public String encode(List<String> strs) {
	if (strs == null) {
		return "";
	}
	StringBuilder builder = new StringBuilder();

	for(String currentString: strs) {
		builder.append(currentString.length());
		builder.append(SEPARATOR);
		builder.append(currentString);	
	}
	return builder.toString();
}

// "5444#Hello5#World"


public List<String> decode(String str) {
	if (str == null) {
		return new ArrayList();
	}
	
	int i = 0;
	List<String> result = new ArrayList();

	while (i < str.length()) {
		int separatorLocation = str.indexOf(SEPARATOR, i);
		int length = Integer.valueOf(str.substring(i, separatorLocation));
		result.add(str.substring(separatorLocation + 1, separatorLocation + length + 1));
		i = separatorLocation + length + 1;
	}
	return result;
}
}