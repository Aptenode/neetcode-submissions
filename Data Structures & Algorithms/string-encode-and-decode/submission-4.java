class Solution {

    private final static String SEPARATOR = "#";


    public String encode(List<String> strs) {
	if (strs.size() == 0) {
		return "";
	}

	StringBuilder builder = new StringBuilder();

	for (String element: strs) {
		builder.append(element.length());
		builder.append(SEPARATOR);
		builder.append(element);
	}

	return builder.toString();
       
}

// "5#Hello5#World"

public List<String> decode(String str) {
	if (str == "") {
		return new ArrayList();
	}

	List<String> result = new ArrayList();

	int i = 0;

    while(i < str.length()) {
        int j = str.indexOf(SEPARATOR, i);
		int length = Integer.parseInt(str.substring(i, j));
		result.add(str.substring(j + 1, j + length + 1));
		i = j + 1 + length;
    }

    return result;
}
}
