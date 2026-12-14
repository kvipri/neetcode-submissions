class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    continue;
                }

                int val = board[r][c] - '1';
                int bit = 1 << val;
                int boxIdx = (r / 3) * 3 + (c / 3);

                // Check if the bit is already set in row, column, or 3x3 box
                if ((rows[r] & bit) != 0 || (cols[c] & bit) != 0 || (boxes[boxIdx] & bit) != 0) {
                    return false;
                }

                // Set the bit in all three tracking masks
                rows[r] |= bit;
                cols[c] |= bit;
                boxes[boxIdx] |= bit;
            }
        }

        return true;
    }
}