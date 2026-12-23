class Solution {


/*
For encoding I'm thinking of the Following shape <NB_CHAR_TO_READ><SEPARATOR><STRING>. By doint that i'm going to be able from the separator to know how many char i have to read.

encode time: O(n) where n is the number of element of all the strings.
encode space: O(n) we are going to use a Builder of the size approximatively of the n * 2 in worst case, 


decode time: O(n) where n is the length of the string. We are going to run to each pointer from the string. We are going to use substring in addition that cost O(n).
decode space: O(n). because of the size of the output, we are going to store all the n string in a list.
*/


private final static String SEPARATOR = "#";


/*
["Hello", "World"]
           ^  

"5#Hello5#World"


*/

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
["Hello", "World"]
           ^  

"5  #  H  e  l  l  o  5  #  W  o  r  l  d"
                      p
 0  1  2  3  4  5  6  7  8  9 10 11 12 13

length=5
res=["Hello"]

*/

public List<String> decode(String str) {

	int pointer = 0;
	List<String> result = new ArrayList<>();

	while(pointer < str.length()) {
		int separatorIndex = str.indexOf(SEPARATOR, pointer);
		int length = Integer.valueOf(str.substring(pointer, separatorIndex));
		
		String word = str.substring(separatorIndex + 1, separatorIndex + length + 1);

		result.add(word);
		pointer = separatorIndex + length + 1;
	}	

	return result;
}
}





