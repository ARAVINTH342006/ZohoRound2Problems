class Solution {
    public int totalNQueens(int n) {
        char[][] board=new char[n][n];
        for(int i=0;i<n;++i){
            for(int j=0;j<n;++j){
                board[i][j]='.';
            }
        }
        int[] count={0};
        queenPlace(0,board,count);
        return count[0];
    }
    public void queenPlace(int col,char[][] board,int[] count){
        if(col==board.length){
            count[0]++;
            return;
        }
        for(int row=0;row<board.length;++row){
            board[row][col]='Q';
            if(safe(row,col,board)){
                queenPlace(col+1,board,count);
            }
            board[row][col]='.';
        }
    }
    public boolean safe(int row,int col,char[][] board){
        for(int i=col-1;i>=0;i--){
            if(board[row][i]=='Q') return false;
        }
        for(int i=row-1,j=col-1;i>=0 && j>=0 ;i--,j--){
            if(board[i][j]=='Q') return false;
        }
        for(int i=row+1,j=col-1;i<board.length && j>=0 ;i++,j--){
            if(board[i][j]=='Q') return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Solution sol=new Solution();
        System.out.println(sol.totalNQueens(4));
    }
}
