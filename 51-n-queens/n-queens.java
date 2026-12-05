class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        List<List<Integer>> l = new ArrayList<>(); // To Store the index of queen stored
        char board[][] = new char[n][n];
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                board[i][j] = '.';
            }
        }
        func(0, n, board, res, l);
        return res;
    }
    public static void func(int idx, int n, char board[][], List<List<String>> res, List<List<Integer>> l)
    {
        if(idx == n)
        {
            List<String> list = new ArrayList<>();
            for(int i = 0; i < n; i++)
            {
                String str = new String(board[i]);
                list.add(str);
            }
            res.add(new ArrayList<>(list));
            return;
        }
        for(int j = 0; j < n; j++)
        {
            if(check(idx, j, n, board, l))
            {
                l.add(new ArrayList<>(Arrays.asList(idx, j)));
                board[idx][j] = 'Q';
                func(idx + 1, n, board, res, l);
                // Backtracking
                board[idx][j] = '.';
                l.remove(l.size() - 1);
            }
        }
    }
    public static boolean check(int i, int j, int n, char board[][], List<List<Integer>> l)
    {
        for(int k = 0; k < l.size(); k++)
        {
            int r = l.get(k).get(0), c = l.get(k).get(1);
            if(r == i || c == j)
                return false;
        }
        // Upper-left diagonal
        int r = i - 1;
        int c = j - 1;
        while (r >= 0 && c >= 0) 
        {
            ArrayList<Integer> l1 = new ArrayList<>();
            l1.add(r);
            l1.add(c);
            if(l.contains(l1))
                return false;
            r--;
            c--;
        }

        // Upper-right diagonal
        r = i - 1;
        c = j + 1;
        while (r >= 0 && c < board[0].length) 
        {
            ArrayList<Integer> l1 = new ArrayList<>();
            l1.add(r);
            l1.add(c);
            if(l.contains(l1))
                return false;
            r--;
            c++;
        }
        return true;
    }
}