class Solution {

/*
I'm thinking of using an Map<String, List<String>>. We are running on the input strs once. each time i'm going from the current str to run through each char and count the freq of each char. Convert all the freq as a string as a kind of code. And add it as the key of the map and add the word in the value list.
By doing that each word getting the same combination of letter (frequencies of each char) is going to get the same key and so land on the same list. at the end we have to return all the map values in a list.


time: O(n * m) where n is the number of words of the input and m the longest word of the input. we are running through them once.

space: O(n) we are going to store all the input in a map of the size of n the length of the array in worst case.


*/


/*
   ["act","pots","tops","cat","stop"]
                               ^ 

map[{"1,0,1,...,1,...", (act,cat)}, {"0,0,1,...,1,...,1,...", (pots,tops, stop)}]

res[]
*/


public List<List<String>> groupAnagrams(String[] strs) {
	
	List<List<String>> result = new ArrayList<>();

	Map<String, List<String>> anagrams = new HashMap<>();

	for(String str : strs) {
		String strFreqCode = this.getAnagramFreqCode(str);
		anagrams.putIfAbsent(strFreqCode, new ArrayList<>());
		anagrams.get(strFreqCode).add(str);
	}

	for(Map.Entry<String, List<String>> element : anagrams.entrySet()) {
		List<String> currentAnagrams = element.getValue();
		result.add(currentAnagrams);
	}

	return result;
}

/*

    a  c  t
       ^
    0  1  2
freq=[1,0,1,...,1,...]


"1,0,1,...,1,..."
*/

private String getAnagramFreqCode(String str) {
	int[] frequencies = new int[26];

	for(char c : str.toCharArray()) {
		frequencies[c - 'a']++;
	}

	return Arrays.toString(frequencies);
}

}
















