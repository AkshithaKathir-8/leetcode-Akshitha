// Last updated: 12/15/2026, 7:37:19 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int sum=0;
4        int maxsum = Integer.MIN_VALUE;
5        for(int i=0;i<nums.length;i++){
6            sum+=nums[i];
7            maxsum=Math.max(sum,maxsum);
8            if(sum<0){
9                sum=0;
10            }
11        }
12        return maxsum;
13    }
14}
15// KADANES'S ALGORITHM
16
17// class Solution {
18//     public int maxSubArray(int[] nums) {
19//       int currentmax=nums[0];
20//       int max = nums[0];
21//       for(int i=1;i<nums.length;i++){
22//         currentmax = Math.max(nums[i],nums[i]+currentmax);
23//         max = Math.max(currentmax,max);
24//       }  
25//       return max;
26//     }
27// }