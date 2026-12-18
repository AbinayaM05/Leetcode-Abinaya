// Last updated: 12/18/2026, 1:27:44 PM
1class Solution {
2    public int[][] matrixReshape(int[][] mat, int r, int c) {
3   
4        int rows = mat.length;
5        int cols = mat[0].length;
6        
7        if((rows * cols) != (r * c)) return mat;
8      
9        int[][] output = new int[r][c];
10        int output_rows = 0;
11        int output_cols = 0;
12        
13        for(int i = 0; i < rows; i++)
14        {
15            for(int j = 0; j < cols; j++)
16            {
17                output[output_rows][output_cols] = mat[i][j];
18                output_cols++;
19                
20                if(output_cols == c)
21                {
22                    output_cols = 0;
23                    output_rows++;
24                }
25            }
26        }
27        
28        return output;
29    }
30}