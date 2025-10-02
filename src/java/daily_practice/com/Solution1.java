package java.daily_practice.com;

class Solution1 {
//    public int maxAreaOfIsland(int[][] grid) {
//        int R=grid.length;
//        int C=grid[0].length;
//        boolean[][] visited=new boolean[R][C];
//        int max=0;
//        for(int i=0;i<R;++i){
//            for(int j=0;j<C;++j){
//                if(!visited[i][j] && grid[i][j]==1){
//                    visited[i][j]=true;
//                    max=Math.max(dfs(i,j,visited,grid,R,C),max);
//                }
//            }
//        }
//        return max;
//    }
//    int[] row={-1,0,1,0};
//    int[] col={0,1,0,-1};
//    public int dfs(int r,int c,boolean[][] visited,int[][] grid,int R,int C){
//        if(grid[r][c]==0) return 0;
//        for(int i=0;i<4;++i){
//            if(r+row[i]>=0 && c+col[i]>=0 && r+row[i]<R && c+col[i]<C && !visited[r][c]){
//                visited[r][c]=true;
//                return 1+dfs(r+row[i],c+col[i],visited,grid,R,C);
//            }
//        }
//        return 0;
//    }

    public static void main(String[] args) {
//        Solution1 sol=new Solution1();
//        //int[][] grid={{0,0,1,0,0,0,0,1,0,0,0,0,0},{0,0,0,0,0,0,0,1,1,1,0,0,0},{0,1,1,0,1,0,0,0,0,0,0,0,0},{0,1,0,0,1,1,0,0,1,0,1,0,0},{0,1,0,0,1,1,0,0,1,1,1,0,0},{0,0,0,0,0,0,0,0,0,0,1,0,0},{0,0,0,0,0,0,0,1,1,1,0,0,0},{0,0,0,0,0,0,0,1,1,0,0,0,0}};
//        int[][] grid={{0,0,0,1,1,1,0},{1,0,0,0,1,1,0}};
       // System.out.println(sol.maxAreaOfIsland(grid));
    }
}