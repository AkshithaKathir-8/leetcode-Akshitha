// Last updated: 12/8/2026, 7:35:45 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        Arrays.sort(nums);
4        for(int i=1;i<nums.length;i++){
5        if(nums[i]==nums[i-1])
6        return true;
7        }return false;
8    }
9}