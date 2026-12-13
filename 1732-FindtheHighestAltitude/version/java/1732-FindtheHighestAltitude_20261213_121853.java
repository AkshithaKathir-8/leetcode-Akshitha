// Last updated: 12/13/2026, 12:18:53 PM
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int res=0;
4        int max=0;
5        for(int n :gain){
6            res+=n;
7            if(res>0){//not necessary to add if statement
8            max = Math.max(res,max);
9            }
10        }
11        return max;
12    }
13}