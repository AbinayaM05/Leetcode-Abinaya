// Last updated: 12/18/2026, 1:32:48 PM
1class Solution {
2    public int diagonalSum(int[][] arr) {
3        
4        int sum = 0;
5
6        for(int i = 0; i < arr.length; i++){
7            
8            for(int j = 0; j < arr.length; j++){
9
10                if(i == j || i + j == arr.length - 1){
11
12                    sum += arr[i][j];
13                }
14            }
15        }
16        return sum;
17    }
18}