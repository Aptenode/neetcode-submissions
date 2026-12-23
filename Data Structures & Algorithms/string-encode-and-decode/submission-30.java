class Solution {


/*
I'm thinking of using a serparator, and so for each word, encode it by get first the length of the word, followed by the separator and at the end the word. For the decode, it's going to be the opposite so read the number from the define index until the next separator and substring the length previously get and extract characters from the separator.

encode time: O(n), where n is the number of elements of the input. We are going to run through all of them + using Builder.tostring() still remaining O(n)
encode space: O(n), we are going to use a StringBuilder to generate the output. the Builder is going to have more than the size of the input.


decode time: O(n), where n is the number of elements of the input. We are using pointer ans indexOf methode and substring letting the complexity to O(n).
decode space: O(n) we are going to store the main part of the input in a list of string. Plus we use substring methode creating in memory array.

*/

private final static String SEPARATOR = "#";

/*
hello
World

5#hello5#World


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
hello
World

5  #  h  e  l  l  o  5  #  W  o  r  l  d
                     ^
0  1  2  3  4  5  6  7  8  9  10 11 12 13

separatorIndex=8
length=5
*/

public List<String> decode(String str) {
	List<String> result = new ArrayList<>();
	int i = 0;

	while(i < str.length()) {
		int separatorIndex = str.indexOf(SEPARATOR, i);
		String rawLength = str.substring(i, separatorIndex);
		int length = Integer.valueOf(rawLength);
		
		String word = str.substring(separatorIndex + 1, separatorIndex + length + 1);
		result.add(word);

		i = separatorIndex + length + 1;
	}

	return result;
}


}
















