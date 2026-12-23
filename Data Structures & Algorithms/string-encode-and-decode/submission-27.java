class Solution {
/*
I thinking of using pointer and sperator, and so for the encode i'm going to loop through all the elements and with a string Builder i'm going to create the encoded string.
for instance:

"Hello","World"

5#Hello5#World

The decode methode is going to first read from the first pointeur, until it reach the index of the sperator, the length of the first chunks, 
and do it again and again until nothing left.

so in terme of complexity:

encode time : O(n), where n is the number of element of the input
encode space : O(n + L), i'm using a StringBuilder, that is going to store the lengh of all the words + the size of each of them + the separator

decode time: O(n), where n is the length of the all the strings, 
decode space: O(), i'm going to store each chunck in a list so the list is going to store all the input.

*/


private final static String SEPARATOR = "#";



/*
["Hello","World"]
          ^
builder="5#Hello5#World"
*/
public String encode(List<String> strs) {

	StringBuilder builder = new StringBuilder();	

	for(String str: strs) {
		builder.append(String.valueOf(str.length()));
		builder.append(SEPARATOR);
		builder.append(str);
	}
	return builder.toString();
}

/*

5 # H e l l o 5 # W o  r  l  d
              p
0 1 2 3 4 5 6 7 8 9 10 11 12 13

p=7
s=8
length=5
word=
["Hello","W o  r  l  d
"]
*/

public List<String> decode(String str) {	

    List<String> result = new ArrayList<>();
	int pointer = 0;
	while(pointer < str.length()) {
		int separator = str.indexOf(SEPARATOR, pointer);
		String rawLength = str.substring(pointer, separator);
		int length = Integer.valueOf(rawLength);
		String word = str.substring(separator + 1, separator + length + 1);

		result.add(word);
		pointer = separator + length + 1;

	}

	return result;
}
}













