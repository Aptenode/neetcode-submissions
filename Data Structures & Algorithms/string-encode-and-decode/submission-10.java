class Solution {

private final static String SEPARATOR = "#";

 public String encode(List<String> strs) {
        if (strs == null || strs.size() < 1) {
            return "";
        }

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
	if (str == null || str == "") {
		return new ArrayList();
	}

	List<String> result = new ArrayList();
	
	int i = 0;
	while(i < str.length()) {
		int j = str.indexOf(SEPARATOR, i);
		int length = Integer.valueOf(str.substring(i, j));
		result.add(str.substring(j + 1, j + length + 1));
		i = j + length + 1;
	}
	return result;
}	
}
