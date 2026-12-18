// Last updated: 12/18/2026, 2:52:54 PM
1class Solution {
2    public boolean isPalindrome(ListNode head) {
3        List<Integer> arr = new ArrayList<>();
4
5        while (head != null) {
6            arr.add(head.val);
7            head = head.next;
8        }
9
10        int left = 0;
11        int right = arr.size() - 1;
12
13        while (left < right) {
14            if (!arr.get(left).equals(arr.get(right))) {
15                return false;
16            }
17            left++;
18            right--;
19        }
20
21        return true;        
22    }
23}