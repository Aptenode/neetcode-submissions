class Solution {


    // Time complexity : O(n^2) because i have to loop, so it's not linear ? 
    // Space complexity : O(n) because i have on HashSet, Can I fixe the size to get 0(1) complexity ? 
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
