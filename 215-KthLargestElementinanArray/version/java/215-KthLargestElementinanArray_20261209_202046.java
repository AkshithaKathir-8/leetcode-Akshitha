// Last updated: 12/9/2026, 8:20:46 PM
1class Solution {
2    public int findKthLargest(int[] nums, int k) {
3     PriorityQueue <Integer> p =  new PriorityQueue<>();
4     for(int i=0;i<nums.length;i++){
5        p.offer(nums[i]);
6        if(p.size()>k)
7        p.poll();
8     }  
9     return p.peek();
10    }
11}