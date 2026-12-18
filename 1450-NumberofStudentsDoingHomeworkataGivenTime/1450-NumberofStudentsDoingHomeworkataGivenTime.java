// Last updated: 12/18/2026, 2:52:10 PM
1class Solution {
2    public int busyStudent(int[] startTime, int[] endTime, int queryTime) {
3        int cnt = 0;
4        for (int i = 0; i < startTime.length; i++) {
5            if (queryTime >= startTime[i] && queryTime <= endTime[i]) {
6                cnt++;
7            }
8        }
9        return cnt;
10    }
11}