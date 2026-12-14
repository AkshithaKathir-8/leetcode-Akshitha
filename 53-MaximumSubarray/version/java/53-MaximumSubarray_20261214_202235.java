// Last updated: 12/14/2026, 8:22:35 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3      int currentmax=nums[0];
4      int max = nums[0];
5      for(int i=1;i<nums.length;i++){
6        currentmax = Math.max(nums[i],nums[i]+currentmax);
7        max = Math.max(currentmax,max);
8      }  
9      return max;
10    }
11}