// Last updated: 12/11/2026, 8:06:35 PM
1class Solution {
2    public int thirdMax(int[] nums) {
3        long first = Long.MIN_VALUE;
4        long sec = Long.MIN_VALUE;
5        long third = Long.MIN_VALUE;
6        
7        for(int i=0;i<nums.length;i++){
8           first=Math.max(first,nums[i]);
9        }
10        for(int i=0;i<nums.length;i++){
11           if(nums[i]<first)
12           sec=Math.max(sec,nums[i]);
13        }
14        for(int i=0;i<nums.length;i++){
15           if(nums[i]<sec)
16           third=Math.max(third,nums[i]);
17        }
18        return third==Long.MIN_VALUE?(int)first:(int)third;
19    }
20}