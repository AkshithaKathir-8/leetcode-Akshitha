// Last updated: 12/13/2026, 12:37:30 PM
1class Solution {
2    public int minStartValue(int[] nums) {
3        int sum=0;
4        int min=0;
5        for(int n:nums){
6            sum+=n;
7            if(sum<1){
8                min=Math.min(min,sum);
9            }
10        }
11        return 1-min;
12    }
13}