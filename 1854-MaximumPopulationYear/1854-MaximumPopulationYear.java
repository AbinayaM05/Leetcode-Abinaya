// Last updated: 12/21/2026, 9:04:30 AM
1class Solution {
2    public int maximumPopulation(int[][] logs) {
3        
4        int[] year = new int[2051];
5
6		
7        for(int[] log : logs){
8            
9            year[log[0]] += 1;
10            year[log[1]] -= 1;
11        }
12        
13        int maxNum = year[1950], maxYear = 1950;
14
15        for(int i = 1951; i < year.length; i++){
16            year[i] += year[i - 1];  // Generating Prefix Sum
17            
18            if(year[i] > maxNum){
19                maxNum = year[i];
20                maxYear = i;
21            }
22        }
23        
24        return maxYear;
25    }
26}