// Last updated: 12/8/2026, 7:46:15 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int count=0;
4        int max=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==1)
7            count++;
8            else if(nums[i]==0){
9                max=Math.max(max,count);
10                count=0;
11            }
12        }
13        return Math.max(max,count);
14    }
15}