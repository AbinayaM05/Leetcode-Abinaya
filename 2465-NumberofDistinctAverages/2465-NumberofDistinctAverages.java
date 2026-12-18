// Last updated: 12/18/2026, 2:56:33 PM
1class Solution {
2    public int distinctAverages(int[] nums) {
3
4        HashSet<Double> set = new HashSet<>();
5        Arrays.sort(nums);
6
7        int left=0; int right=nums.length-1;
8
9        while(left<right){
10
11            double avg = (nums[left]+nums[right])/2.0;
12            set.add(avg);
13            left++;
14            right--;
15        }
16        return set.size();
17        
18    }
19}