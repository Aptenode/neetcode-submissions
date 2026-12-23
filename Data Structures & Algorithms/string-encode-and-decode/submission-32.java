class Solution {

/*

I'm thinking of using the Following structure <NbChar><SEPARATOR><String>. And so by doing that i'm going to run through the list of string to generate the unique concatenate string.

time: O(n) where n is the concatenation of all the strs's element length + for each the required element <NbChar><SEPARATOR>.
space: O(n) we are going to use a string Builder that at least has the size of the input.

For the decode we are going to take the string, run through each char, get the first index of SEPARATOR, substring the length to read, substring the real Word add it to a list and move the pointers.


time: O(n), we are running through each char of the string, through pointer or substring methodes.
space: O(n) we are at the end storing the main part of the string in a list. In addition substring create array of the string in JVM memory.

*/

private final static String SEPARATOR = "#";


/*
     []
""
     ["hello", "world"]

5  #  h  e  l  l  o  5  #  w  o  r  l  d
i  j
0  1  2  3  4  5  6  7  8  9 10 11 12 13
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
     ["hello", "world"]

5  #  h  e  l  l  o  5  #  w  o  r  l  d
   i                 i  s
0  1  2  3  4  5  6  7  8  9 10 11 12 13

["h  e  l  l  o", "w  o  r  l  d"]

*/



public List<String> decode(String str) {
	
	List<String> result = new ArrayList<>();	
	int i = 0;

	while(i < str.length()) {
		int separator = str.indexOf(SEPARATOR, i);
		int length = Integer.parseInt(str.substring(i, separator));
		String word = str.substring(separator + 1, separator + length + 1);

		result.add(word);

		i = separator + length + 1;
	}

	return result;
}
}














