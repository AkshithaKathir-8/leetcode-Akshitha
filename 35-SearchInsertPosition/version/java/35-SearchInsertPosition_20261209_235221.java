// Last updated: 12/9/2026, 11:52:21 PM
1
2class Solution {
3    public int searchInsert(int[] nums, int target) {
4
5        for (int i = 0; i < nums.length; i++) {
6
7            if (nums[i] >= target) {
8                return i;
9            }
10        }
11
12        return nums.length;
13    }
14}
15