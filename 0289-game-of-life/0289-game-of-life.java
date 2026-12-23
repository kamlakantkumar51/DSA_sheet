
class Solution {
    public void gameOfLife(int[][] board) {

        int rows = board.length;
        int cols = board[0].length;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                int liveNeighbours = 0;

                // Check all 8 neighbouring cells
                for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
                    for (int colOffset = -1; colOffset <= 1; colOffset++) {

                        // Skip the current cell
                        if (rowOffset == 0 && colOffset == 0) {
                            continue;
                        }

                        int neighbourRow = row + rowOffset;
                        int neighbourCol = col + colOffset;

                        // Check boundaries and count live neighbours
                        if (neighbourRow >= 0 && neighbourRow < rows &&
                            neighbourCol >= 0 && neighbourCol < cols &&
                            (board[neighbourRow][neighbourCol] == 1 ||
                             board[neighbourRow][neighbourCol] == 2)) {
                                
                            liveNeighbours++;
                        }
                    }
                }
                // Live cell dies
                if (board[row][col] == 1 &&
                    (liveNeighbours < 2 || liveNeighbours > 3)) {
                    board[row][col] = 2;
                }
                // Dead cell becomes alive
                else if (board[row][col] == 0 && liveNeighbours == 3) {
                    board[row][col] = 3;
                }
            }
        }
        // Convert temporary states into final states
        for (int[] currentRow : board) {
            for (int col = 0; col < cols; col++) {
                currentRow[col] %= 2;
            }
        }
    }
}
