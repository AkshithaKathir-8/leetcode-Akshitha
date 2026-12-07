// Last updated: 12/7/2026, 6:52:22 PM
1class Solution {
2    public int singleNumber(int[] nums) {
3        for(int i=0;i<nums.length;i++){
4            int count=0;
5            for(int j=0;j<nums.length;j++){
6                if(nums[i]==nums[j])
7                count++;
8            }
9            if(count == 1)
10            return nums[i];
11          }
12        return -1;
13    }
14}