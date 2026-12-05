class Solution {
    private boolean[] rows;
    private boolean[] cols;
    private boolean[] diag1;
    private boolean[] diag2;
    public List<List<String>> solveNQueens(int n) {
        // 5/12, I won't settle for a life that I don't want. 
        // By anyway, I'll make that shit happen, make me become billionaires. 
        // Just assert it, until it really happens and everybody laughed me must shut the fuck up... 
        // --------------------------------------
        // Intuition: This problem is classic. The only rule is how to put the Queen. Whenever I encounter new space, I will check whether I can put a Queen there. The condition is that the queen won't be attacked by any other ones. I maintain 4 arrays consists of banned directions. If that new place can surpass all banned rules, we place a Queen there. 
        // these boolean arrays are intitialized with all false elements
        rows = new boolean[n];
        cols = new boolean[n];
        diag1 = new boolean[2 * n];
        diag2 = new boolean[2 * n];
        List<List<String>> res = new ArrayList<>();
        List<String> candidates = new ArrayList<>();
        backtracking(res, candidates, n, 0, 0, 0);
        return res;
    }   
    private void backtracking(List<List<String>> res, List<String> candidates, int n, int i, int j, int k)
    {
        // j is row index, k is col index and i is the number of queens
        if (j == n || k == n)
        {
            if (i == n)
                res.add(new ArrayList<>(candidates));
            return;
        }

        if (isSafe(j, k, n))
        {
            StringBuilder aRow = new StringBuilder();
            for (int z = 0; z < n; ++z)
            {
                if (z == k)
                {
                    aRow.append('Q');
                }
                else
                    aRow.append('.');
            }
            candidates.add(aRow.toString());
            rows[j] = true;
            cols[k] = true;
            diag1[n + k - j] = true;
            diag2[k + j] = true;
            // move to the next row because the current row is filled
            backtracking(res, candidates, n, i + 1, j + 1, 0);
            candidates.remove(candidates.size() - 1);
            rows[j] = false;
            cols[k] = false;
            diag1[n + k - j] = false;
            diag2[k + j] = false;
        }
        // move to the next col because the current row is not filled
        backtracking(res, candidates, n, i, j, k + 1);

    }
    private boolean isSafe(int i, int j, int n)
    {
        return !rows[i] && !cols[j] && !diag1[n + j - i] && !diag2[i + j]; 
    }

}
