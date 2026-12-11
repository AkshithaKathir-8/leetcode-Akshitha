// Last updated: 12/12/2026, 12:20:52 AM
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int leftsum=0;
4        int rightsum=0;
5        for(int i=0;i<nums.length;i++){
6            rightsum+=nums[i];
7        }
8        for(int i=0;i<nums.length;i++){
9            rightsum-=nums[i];
10            if(leftsum==rightsum)
11            return i;
12            else
13            leftsum+=nums[i];
14        }
15        return -1;
16    }
17}