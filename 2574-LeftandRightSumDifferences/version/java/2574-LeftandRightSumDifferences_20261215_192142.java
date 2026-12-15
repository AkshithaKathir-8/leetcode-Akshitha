// Last updated: 12/15/2026, 7:21:42 PM
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int rightsum=0;
4        for(int i=0;i<nums.length;i++){
5            rightsum+=nums[i];
6        }
7        int left[] = new int[nums.length];
8        for(int i=nums.length-1;i>=0;i--){
9            for(int j=i-1;j>=0;j--){
10               left[i]+=nums[j];
11            }
12        }
13        for(int i=0;i<nums.length;i++){
14            rightsum-=nums[i];
15            nums[i]=Math.abs(rightsum-left[i]);
16        }
17        return nums;
18    }
19}