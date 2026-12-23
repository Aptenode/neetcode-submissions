class Solution {


private final static String SEPARATOR = "#";

public String encode(List<String> strs) {
	if (strs == null) {
		return "";
	}

	StringBuilder builder = new StringBuilder();

	for (String str : strs) {
		builder.append(str.length());
		builder.append(SEPARATOR);
		builder.append(str);
	}
    return builder.toString();
}

// "5#Hello5#World"


public List<String> decode(String str) {
	if (str == null) {
		return new ArrayList();
	}

	List<String> result = new ArrayList();

	int i = 0;

	while(i < str.length()) {
		int separator = str.indexOf(SEPARATOR, i);
		int length = Integer.valueOf(str.substring(i, separator));
		result.add(str.substring(separator + 1, separator + length + 1));
		i = separator + length + 1;
	}
	return result;
}		
}
