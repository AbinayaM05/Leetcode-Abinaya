// Last updated: 12/18/2026, 2:55:13 PM
1class Solution {
2    public int[] distinctDifferenceArray(int[] nums) {
3        HashMap<Integer, Integer> prefix = new HashMap<>();
4        HashMap<Integer, Integer> suffix = new HashMap<>();
5        int[] result = new int[nums.length];
6        for (int x: nums) {
7            suffix.put(x, suffix.getOrDefault(x, 0) + 1);
8        }
9        for (int i = 0; i < nums.length; i++) {
10            Integer x = nums[i];
11            prefix.put(x, prefix.getOrDefault(x, 0) + 1);
12            suffix.put(x, suffix.get(x) - 1);
13            if (suffix.get(x) == 0) {
14                suffix.remove(x);
15            }
16            result[i] = prefix.size() - suffix.size();
17        }
18        return result;
19    }
20}