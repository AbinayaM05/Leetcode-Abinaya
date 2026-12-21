// Last updated: 12/21/2026, 9:01:17 AM
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3
4        int sum = 0;
5
6        for(int num : nums){
7            sum += num;
8        }
9
10        int leftSum = 0;
11        int rightSum = sum;
12
13        for(int i = 0; i < nums.length; i++){
14
15            rightSum -= nums[i];
16
17            if(leftSum == rightSum){
18                return i;
19            }
20
21            leftSum += nums[i];
22        }
23
24        return -1;
25    }
26}