// Last updated: 12/21/2026, 9:39:35 AM
1class Solution {
2    public int[] finalPrices(int[] prices) {
3        int[] ans = prices.clone();
4        Deque<Integer> stack = new ArrayDeque<>();
5
6        for (int i = 0; i < prices.length; i++) {
7            while (!stack.isEmpty() && prices[stack.peek()] >= prices[i]) {
8                ans[stack.pop()] -= prices[i];
9            }
10            stack.push(i);
11        }
12
13        return ans;
14    }
15}