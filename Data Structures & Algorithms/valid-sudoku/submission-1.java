class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[][] squareCount = new int[9][9];
        int[][] rowCount = new int[9][9];
        int[][] columnCount = new int[9][9];
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j] == '.'){
                    continue;
                }
                int val = (board[i][j] - '0') - 1;
                int squareIndex = (i/3)*3 + (j/3);
                rowCount[i][val]++;
                columnCount[j][val]++;
                squareCount[squareIndex][val]++;
                if(rowCount[i][val] > 1 || columnCount[j][val] > 1 || squareCount[squareIndex][val] > 1){
                    return false;
                }
            }
        }
        return true;
    }
}