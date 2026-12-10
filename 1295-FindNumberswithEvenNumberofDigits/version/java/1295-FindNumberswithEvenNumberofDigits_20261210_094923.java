// Last updated: 12/10/2026, 9:49:23 AM
1class Solution {
2    public int findNumbers(int[] nums) {
3        int count=0;
4        for(int num:nums){
5            String s = String.valueOf(num);
6            if(s.length()%2==0)
7            count++;
8        }
9        return count;
10    }
11}