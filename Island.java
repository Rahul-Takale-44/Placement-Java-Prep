public class Island {

    public static void main(String[] args) {

        char[][] arr = { 
                {'1','0','1','0','1'},
                {'1','0','1','0','0'},
                {'1','0','0','0','1'}
        };

        int n = arr.length;
        int m = arr[0].length;

        boolean[][] visit = new boolean[n][m];

        int islands = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (arr[i][j] == '1' && !visit[i][j]) {
                    dfs(i, j, arr, visit, n, m);
                    islands++; 
                }
            }
        }

        System.out.println("islands: "+ islands);
    }

    public static void dfs(int r, int c,
                           char[][] arr,
                           boolean[][] visit,
                           int n,
                           int m) {

        if (r<0 || c<0 || r>=n || c>=m)
            return;

        if (arr[r][c]=='0' || visit[r][c])
            return;

        visit[r][c] = true;

        dfs(r + 1, c, arr, visit, n, m); 
        dfs(r - 1, c, arr, visit, n, m); 
        dfs(r, c + 1, arr, visit, n, m); 
        dfs(r, c - 1, arr, visit, n, m);
    }
}