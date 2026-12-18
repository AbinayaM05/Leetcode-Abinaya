// Last updated: 12/18/2026, 1:37:24 PM
1class Solution {
2    public int[][] construct2DArray(int[] original, int m, int n) {
3        int o=original.length;
4        if  (o != m * n){
5          return  new int[0][0];
6        }
7         int[][] output = new int[m][n];
8        
9        int k=0;
10        int i=1;
11         while(k<o){
12            
13            if (i<m+1){
14               for(int j=0;j<n;j++){
15                 output[i-1][j]=  original[k]; 
16                  k=k+1;      
17                 }
18                 i=i+1;
19             }
20             
21        
22        }
23        return output;
24    }
25}