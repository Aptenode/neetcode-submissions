class Solution {


    /*

    that remind/recall me the valid palindrome, I had to use two pointers and make it mouve, each time (from the begining and end). 
    I had to skip when It wasn't a LettreOrDigit.

    I'm thinking of using a decision tree, and move pointer from begining and end.
    So i could have something like, with two pointers L at the begining and R at the end.
                    L   R
                    ababd
                     / \
   That can't work

   I thinking of how use a decision tree with backtracking because i know it's topic of DP, so all start by graph and so decision tree.

                    ababd 
                   / \
                  [b] [ab]
               /  \    /  \
           [a]   [ba] [a] [aba]
                             \
                              [abab]
                               \
                               [ababd]

    

    
    
        By generating all the combination/decisions i'm gonna use an helper to validation to each node creation if it is a valide.


        I'm evaluating using a TrieNode
        abbc

        [a, b, c, ...]     a
        [a, b, c, ...]     b
        [a, b, c, ...]     b
                           c  


        I don't even know what structure do i need to use.
        I need to keep track of the oder of letter, so a stack could have be usefull
        
        ababd
           ^
        [a,b,]

      With stack or set is not helpfull

                    L R
                    ababd
                     / \



        After our talk without checking the hints:


                 a  b  a  b  d
                    LR
        I can set initially L and R pointer to input.length / 2 (I have to handle with %2 if the middle is one letter or two)
        and make it mouve so L - 1 until L >=0 and R < input.length 
        At each motion of L or R if it's stil the same char i Can save the record and the location of the pointers
        But how can i move the begining of the process, after checker the middle of the word.
        I can mabe dot it with a decision tree. and so make our start point move to middle + 1 or middle - 1.
        Do it again and gain until it is out of scope and so => begining > input.length or begining < 0

    
    */

    private int record = 0;
    private int lLocation = -1;
    private int rLocation = -1;


    //a  b  a  b  d
    //LR
    //a  b  b  c
    //0  1  2  3

    //record = 1
    //l=0
    //r=0
    public String longestPalindrome(String s) {

        for(int i = 0; i < s.length(); i++) {
            this.checkPalindrom(s, i, i);
            this.checkPalindrom(s, i, i + 1);
        }
        
        if(lLocation == -1 || rLocation == -1) {
            return "";
        } else {
            return s.substring(lLocation, rLocation + 1);
        } 
    }


    private void checkPalindrom(String s, int left, int right) {
        if(left < 0 || right >= s.length()) {
            return;
        }

        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            record = Math.max(record, right - left + 1);
            if(right - left + 1 == record) {
                lLocation = left;
                rLocation = right;
            }
            left--;
            right++;
        }
    }
}
