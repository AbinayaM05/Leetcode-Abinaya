// Last updated: 12/18/2026, 2:51:35 PM
1import java.util.*;
2
3class Solution {
4  public int findLHS(int[] nums) {
5    Map<Integer, Integer> freq = new HashMap<>();
6    for (int num : nums) {
7      freq.put(num, freq.getOrDefault(num, 0) + 1);
8    }
9
10    int ans = 0;
11    for (int key : freq.keySet()) {
12      if (freq.containsKey(key + 1)) {
13        ans = Math.max(ans, freq.get(key) + freq.get(key + 1));
14      }
15    }
16    return ans;
17  }
18}