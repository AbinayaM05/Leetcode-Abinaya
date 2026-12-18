// Last updated: 12/18/2026, 2:57:06 PM
1public class Solution {
2    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
3        Set<Integer> set1 = new HashSet<>();
4        Set<Integer> set2 = new HashSet<>();
5
6        for (int num : nums1) {
7            set1.add(num);
8        }
9
10        for (int num : nums2) {
11            set2.add(num);
12        }
13
14        int count1 = 0;
15        for (int num : nums1) {
16            if (set2.contains(num)) {
17                count1++;
18            }
19        }
20
21        int count2 = 0;
22        for (int num : nums2) {
23            if (set1.contains(num)) {
24                count2++;
25            }
26        }
27
28        return new int[]{count1, count2};
29    }
30}