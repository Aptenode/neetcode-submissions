class Solution {


    // Time complexity : O(1) because i have to loop, but alway the same amount of number to manage
    // Space complexity : O(1) because i have on HashSet than can store at is max, a fixe number of elem
    public boolean isValidSudoku(char[][] board) {
        if (board == null) {
            return false;
        }

        Set<String> coordinates = new HashSet<>();

        for (int i = 0; i < board.length; i++) {
           for (int j = 0; j < board[i].length; j++) {
                char currentElem = board[i][j];
                if (currentElem != '.') {
                    String row = "row:" + i + "(" + currentElem + ")";
                    String column = "col:" + j + "(" + currentElem + ")"; 
                    String square = "square:" + i / 3 + "," + j / 3 + "(" + currentElem + ")";

                    if (!coordinates.add(row) || !coordinates.add(column) || !coordinates.add(square)) {
                        return false;
                    }
                }            
           } 
        }

        return true;

    }
}
