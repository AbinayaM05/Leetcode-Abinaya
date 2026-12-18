// Last updated: 12/18/2026, 2:54:17 PM
1import java.util.*;
2
3class Solution {
4    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
5        Set<Integer> s1 = new HashSet<>();
6        Set<Integer> s2 = new HashSet<>();
7        List<List<Integer>> ans = new ArrayList<>();
8        ans.add(new ArrayList<>());
9        ans.add(new ArrayList<>());
10
11        for (int i : nums1) {
12            s1.add(i);
13        }
14        
15        for (int i : nums2) {
16            s2.add(i);
17        }
18
19        for (int i : s1) {
20            if (!s2.contains(i)) {
21                ans.get(0).add(i);
22            }
23        }
24
25        for (int i : s2) {
26            if (!s1.contains(i)) {
27                ans.get(1).add(i);
28            }
29        }
30
31        return ans;
32    }
33}