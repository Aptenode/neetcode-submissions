class Solution {
    public boolean isValidSudoku(char[][] board) {
        if (board == null) {
            return false;
        }

        Set<String> coordinates = new HashSet<>();

        for (int i = 0; i < board.length; i++) {
           for (int j = 0; j < board[i].length; j++) {
                char currentElem = board[i][j];
                if (currentElem != '.') {
                    String row = "row:" + j + "(" + currentElem + ")";
                    String column = "col:" + i + "(" + currentElem + ")"; 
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
