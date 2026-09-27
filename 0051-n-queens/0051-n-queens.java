class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        List<String> board=new ArrayList<>();

        for (int i = 0; i < n; i++) {
            board.add(".".repeat(n));
        }


        nQueens(n,0,board,ans);
        return ans;
        
    }
    private void nQueens(int n, int row ,List<String> board ,List<List<String>> ans)
    {
        if(row==n)
        {
            ans.add(new ArrayList<String>(board));
            return;
        }

        for(int j=0;j<n;j++)
        {
            if(isSafe(n,row,j,board))
            {
                String currentRow = board.get(row);

                board.set(row,
                    currentRow.substring(0, j)
                    + "Q"
                    + currentRow.substring(j + 1)
                );
                nQueens(n,row+1,board,ans);

                board.set(row,
                    currentRow.substring(0, j)
                    + "."
                    + currentRow.substring(j + 1)
                );

            }
        }
    }
    private boolean isSafe(int n, int row, int col, List<String> board)
    {
        for(int j=0;j<n;j++)
        {
            if(board.get(row).charAt(j)=='Q') return false;
        }

        for(int i=0;i<n;i++)
        {
            if(board.get(i).charAt(col)=='Q') return false;
        }

        for(int i=row-1, j=col-1;i>=0 && j>=0 ;i--, j--)
        {
            if(board.get(i).charAt(j)=='Q') return false;
        }

        for(int i=row-1, j=col+1;i>=0 && j<n;i--, j++)
        {
            if(board.get(i).charAt(j)=='Q') return false;
        }
        return true;

    }
}