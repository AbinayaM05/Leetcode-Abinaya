// Last updated: 12/18/2026, 3:57:11 PM
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int maxAltitude = 0;
4        int currentAltitude = 0;
5        
6        for (int i = 0; i < gain.length; i++) {
7            currentAltitude += gain[i];
8            maxAltitude = Math.max(maxAltitude, currentAltitude);
9        }
10        
11        return maxAltitude;
12    }
13}