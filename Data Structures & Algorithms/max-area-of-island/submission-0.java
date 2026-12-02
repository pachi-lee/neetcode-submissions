class Solution {
    private static int [][] directions = {{1,0},{-1,0},{0,1},{0,-1}}; //the directions to traverse in dfs
    public int maxAreaOfIsland(int[][] grid) {
        int [] res = new int [1]; //this will be the saved island 
        int r = grid.length;
        int c = grid[0].length; //needed to traverse
        int result = 0; 
        //traverse the graph 
        for (int i = 0; i < r; i++){
            for (int j = 0; j < c; j++){
                if(grid[i][j] == 1){
                res[0] = 0; //initialized and resets at each island
                dfs(grid, i, j, res);
                }
                result = Math.max(result, res[0]);

            }
        }
        return result;
    } 
    public void dfs (int [][] grid, int r, int c, int []res){
        //we need a base case so we know when to stop the call stack 
        //return when out of bounds or when reaching water 
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == 0){
            return;
        }
       
         
        
        //mark to note we visited 
        grid[r][c] = 0;
        res[0]++; 
        //increment the area 
        

        //traverse the island (neighbors)
        for (int [] dir : directions){
            //pass the correct values into the parameter to call on again in dfs 
            dfs(grid, r + dir[0], c + dir[1], res); //here dir[0] refers to row dir[1] refers to col 
        }
        
    }
}
