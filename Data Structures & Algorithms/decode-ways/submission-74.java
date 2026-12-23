class Solution {

public int numDecodings(String s) {
	if(s.charAt(0) == '0') {
		return 0;
	}


	int nMinus2 = 1;
	int nMinus1 = 1;

	for(int i = 2; i <= s.length(); i++) {
		int num = Integer.parseInt(s.substring(i - 2, i));
		
		int current = 0;
		if(num >= 10 && num <= 26) {
			current += nMinus2;
		}

		if(s.charAt(i - 1) != '0') {
			current += nMinus1;
		}

		nMinus2 = nMinus1;
		nMinus1 = current;
	}

	return nMinus1;
}

}













