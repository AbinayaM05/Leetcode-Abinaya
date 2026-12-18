// Last updated: 12/18/2026, 1:51:37 PM
1class Solution {
2    public int heightChecker(int[] heights) {
3        int[] newHeights = new int[heights.length];
4        System.arraycopy(heights, 0, newHeights, 0, heights.length);
5        
6        Arrays.sort(newHeights);
7        
8        int count = 0;
9        for (int i = 0; i < heights.length; i++) {
10            if (heights[i] != newHeights[i]) {
11                count++;
12            }
13        }
14        
15        return count;
16    }
17}