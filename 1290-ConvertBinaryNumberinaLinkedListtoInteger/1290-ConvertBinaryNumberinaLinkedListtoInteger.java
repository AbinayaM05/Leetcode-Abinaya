// Last updated: 12/21/2026, 9:25:55 AM
1class Solution {
2    public int getDecimalValue(ListNode head) {
3        int res = 0;
4        while (head != null) {
5            res = res * 2 + head.val;
6            head = head.next;
7        }
8        return res;
9    }
10}