class Solution {

    int dir[][] = {{0, -1}, {-1, 0}, {0, 1}, {1, 0}};

    private void solve(int r, int c, int bounds[], int land[][], boolean vis[][]){
        int n = land.length;
        int m = land[0].length;
        vis[r][c] = true;

        bounds[2] = Math.max(bounds[2], r);
        bounds[3] = Math.max(bounds[3], c);

        for(int d[] : dir){
            int nr = r + d[0];
            int nc = c + d[1];

            if(nr < n && nr >= 0 && nc >=0 && nc < m && !vis[nr][nc] && land[nr][nc] == 1){
                solve(nr, nc, bounds, land, vis);
            }
        }
    }

    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        boolean [][]vis = new boolean[n][m];
        List<int[]> ans = new ArrayList<>();

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(land[i][j] == 1 && !vis[i][j]){
                    int bounds[] = {i, j, i, j};  
                    solve(i, j, bounds, land, vis);
                    ans.add(bounds);
                }
            }
        }

        return ans.toArray(new int[ans.size()][]); 
    }
}