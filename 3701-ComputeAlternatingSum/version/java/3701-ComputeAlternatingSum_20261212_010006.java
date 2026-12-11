// Last updated: 12/12/2026, 1:00:06 AM
1class Solution {
2    public int alternatingSum(int[] nums) {
3        int evensum=0;
4        int oddsum=0;
5        for(int i=0;i<nums.length;i++){
6            if(i%2==0)
7            evensum+=nums[i];
8            else
9            oddsum+=nums[i];
10        }
11        return evensum-oddsum;
12    }
13}