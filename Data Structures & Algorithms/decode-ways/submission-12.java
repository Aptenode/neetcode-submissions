class Solution {


    /*
        If i get it well
        We are going to have an string of digit.
        I have to find all the possibilities of string to generate different messages.

        1226
          ^
        1,12,2,22,2,6,26
        I dont know why but i have the feeling that we can use maybe two pointers, 
        So a letter is composed of one digit or two.
        and so if run through all the string with one main loop, i trying to find behind i a digit or behind i and i + 1 another digit we know we have 2 possibilities at least
        With two pointer it can't work.
        I'm thinking with a graph

                                /  \
                                1  12
                              / \     / \
                             2  22    2  26
                            / \   \ 
                           2  26   6
                            /
                            6

    
        I have the feeling that I could use an approach  Top down, and make move our current index to 1 or two each time.
        So because i already cross the path of DP and this challenge is in the category that help finding it, but i also think of using a memoising cache
        to avoid compute two time the same node for a specific index.
        So if i begening at the end of the string, i can try to return 1 if index == 0 if it's index < 0 we know that the path is incorrect.

        So without memoising cache it's goign to be O(2^L) where L is the length of the string.
        in terme of space it would be O(L).

        with memoizing cache we run it in time O(L) => O(n), because we compute each index of the array (node in our graph) only one time
    
    */
    public int numDecodings(String s) {
        if(s.length() == 1 && Integer.valueOf(s.charAt(0)) >= 0 &&  Integer.valueOf(s.charAt(0)) <= 26) {
            return 1;
        }

        int[] cache = new int[s.length()];
        Arrays.fill(cache, -1);

        
        return this.dfs(s, 0, cache);
    }

    /*
    
    1  2  2  6
          ^
cac=0  0  0  0
    0  1  2  3
    */
    private int dfs(String s, int index, int[] cache) {
        if(index == s.length()) {
            return 1;
        }

        if(s.charAt(index) == '0') { 
            return 0;
        }

        if(cache[index] != -1) {
            return cache[index];
        }

        int oneDigitWay = this.dfs(s, index + 1, cache);
        int twoDigiway = 0;

        if(index + 1 < s.length()) {
            String element = s.substring(index, index + 2);
            int number = Integer.valueOf(element);
            if(number >= 0 && number <= 26) {
                twoDigiway = this.dfs(s, index + 2, cache);
            }   
        }
        cache[index] = oneDigitWay + twoDigiway;
        return cache[index];
    }
    


}
