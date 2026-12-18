// Last updated: 12/18/2026, 1:39:22 PM
1class Solution {
2    private int gridmax(int[][] grid, int x, int y) {
3        int max1=0;
4        for(int i=x;i<x+3;i++){
5            for(int j=y;j<y+3;j++){
6                max1=Math.max(max1, grid[i][j]);
7            }
8        }
9        return max1;
10    }
11    public int[][] largestLocal(int[][] grid) {
12      int n=grid.length;
13      int [][] max2=new int[n-2][n-2];
14      for(int i=0;i<n-2;i++){
15       for(int j=0;j<n-2;j++){
16            max2[i][j]=gridmax(grid, i, j);       
17            }
18      }
19      return max2;
20    }
21}