package datastructures.graphs.undirected;

public class NumberOfIslands {
	public int numIslands(char[][] grid) {
		//edge case
		if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
		
		int row = grid.length;
		int col = grid[0].length;
		boolean[][] visitedMatrix = new boolean[row][col];
		int islands = 0;
		
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				
				if (!visitedMatrix[i][j] && grid[i][j] == '1') {
					dfs(grid, i, j, visitedMatrix);  //traverse and mark the whole island
					islands++;  //increment island count
				}
			}
		}
		return islands;
	}
	
	private void dfs(char[][] grid, int row, int col, boolean[][] visitedMatrix) {
		//base case - stop if out of bounds, already visited, or water
		if (row < 0 || col < 0 || 
				row >= grid.length || col >= grid[0].length || 
				visitedMatrix[row][col] || grid[row][col] == '0') {
			return;
		}
		
		visitedMatrix[row][col] = true;  //mark current land cell as visited
		
		//recursively visit all four adjacent cells
		dfs(grid, row, col - 1, visitedMatrix);  //go left
		dfs(grid, row - 1, col, visitedMatrix);  //go up
		dfs(grid, row, col + 1, visitedMatrix);  //go right
		dfs(grid, row + 1, col, visitedMatrix);  //go down
	}
	
	public static void main(String[] args) {
		NumberOfIslands problem = new NumberOfIslands();
		
		char[][] grid = {
				{'1', '1', '0', '0'},
				{'1', '0', '0', '0'},
				{'0', '0', '1', '0'},
				{'0', '0', '0', '1'}
		};
		System.out.println("Number of islands: " + problem.numIslands(grid));
	}
}
