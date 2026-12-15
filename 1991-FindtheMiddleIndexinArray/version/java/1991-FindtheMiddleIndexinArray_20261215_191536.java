// Last updated: 12/15/2026, 7:15:36 PM
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int rightsum=0;
4        int leftsum=0;
5        for(int i=0;i<nums.length;i++){
6            rightsum+=nums[i];
7        }
8        for(int i=0;i<nums.length;i++){
9            rightsum-=nums[i];
10            if(rightsum==leftsum)
11            return i;
12            leftsum+=nums[i];
13        }
14        return -1;
15    }
16}