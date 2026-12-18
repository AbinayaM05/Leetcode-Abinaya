// Last updated: 12/18/2026, 1:31:46 PM
1class Solution {
2    public List<Integer> luckyNumbers (int[][] matrix) {
3        int n = matrix.length;
4        int m = matrix[0].length;
5        ArrayList<Integer> ls = new ArrayList<Integer>();
6
7         for (int i=0; i<n; i++){
8             int num = Integer.MAX_VALUE;
9             int index = -1;
10            for (int j=0; j<m; j++){
11                if(matrix[i][j] < num){
12                    num = matrix[i][j];
13                    index = j;
14                }
15            }
16             boolean flag = true;
17             for(int row=0; row<n; row++){
18                 if(matrix[row][index] > num ) flag = false;
19             }
20             if(flag) ls.add(num);
21        }
22
23        return ls;
24    }
25}