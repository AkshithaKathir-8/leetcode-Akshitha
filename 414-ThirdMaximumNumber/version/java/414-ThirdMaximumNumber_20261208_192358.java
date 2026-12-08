// Last updated: 12/8/2026, 7:23:58 PM
1
2import java.util.Arrays;
3
4class Solution {
5    public int thirdMax(int[] nums) {
6
7        Arrays.sort(nums);
8
9        int count = 1;
10        int max = nums[nums.length - 1];
11
12        for (int i = nums.length - 2; i >= 0; i--) {
13
14            if (max!=nums[i]) {
15                count++;
16                max=nums[i];
17            }
18
19            if (count == 3) {
20                return nums[i];
21            }
22        }
23
24        return nums[nums.length-1];
25    }
26}
27