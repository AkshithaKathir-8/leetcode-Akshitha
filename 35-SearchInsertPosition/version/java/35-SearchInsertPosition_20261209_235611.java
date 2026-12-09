// Last updated: 12/9/2026, 11:56:11 PM
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        int res = 0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]==target){
6                res=i;
7                break;
8            }
9                else if(target<nums[i]){
10                res=i;
11                break;
12                }
13                else
14                res=i+1;
15        }
16        return res;
17    }
18}