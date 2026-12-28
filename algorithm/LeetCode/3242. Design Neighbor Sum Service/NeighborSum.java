class NeighborSum {
    private HashMap<Integer, int[]> map = new HashMap<>();
    private int[][] arr;
    private int m;
    private int n;

    public NeighborSum(int[][] grid) {
        arr = grid;
        m = grid.length;
        n = grid[0].length;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                map.put(grid[i][j], new int[] {i, j});
            }
        }
    }
    
    public int adjacentSum(int value) {
        int[] pos = map.get(value);
        int sum = 0;
        int i = pos[0];
        int j = pos[1];

        if(i - 1 >= 0){
            sum += arr[i - 1][j];
        }

        if(i + 1 <= m - 1){
            sum += arr[i + 1][j];
        }

        if(j - 1 >= 0){
            sum += arr[i][j - 1];
        }

        if(j + 1 <= n - 1){
            sum += arr[i][j + 1];
        }

        return sum;
    }
    
    public int diagonalSum(int value) {
        int[] pos = map.get(value);
        int sum = 0;
        int i = pos[0];
        int j = pos[1];

        if(i - 1 >= 0 && j - 1 >= 0) {
			sum += arr[i - 1][j - 1] ;
		}
		if(i - 1 >= 0 && j + 1 <= n - 1) {
			sum += arr[i - 1][j + 1] ;
		}
		if(i + 1 <= m - 1 && j - 1 >= 0) {
			sum += arr[i + 1][j - 1] ;
		}
		if(i + 1 <= m - 1 && j + 1 <= n - 1) {
			sum += arr[i + 1][j + 1] ;
		}

		return sum ;
    }
}

/**
 * Your NeighborSum object will be instantiated and called as such:
 * NeighborSum obj = new NeighborSum(grid);
 * int param_1 = obj.adjacentSum(value);
 * int param_2 = obj.diagonalSum(value);
 */