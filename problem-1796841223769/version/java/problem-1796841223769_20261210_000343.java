// Last updated: 12/10/2026, 12:03:43 AM
1class Solution {
2    public int search(int[] nums, int target) {
3        int l=0,h=nums.length-1;
4        while(l<=h){
5            int mid =l+(h-l)/2;
6            if(nums[mid]==target){
7                return mid;
8            }else if(nums[mid]<target)
9            l=mid+1;
10            else
11            h=mid-1;
12        }return -1;
13}
14}