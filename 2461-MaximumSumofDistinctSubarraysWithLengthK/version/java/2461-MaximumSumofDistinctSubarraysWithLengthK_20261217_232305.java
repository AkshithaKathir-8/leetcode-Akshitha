// Last updated: 12/17/2026, 11:23:05 PM
1class Solution {
2    public long maximumSubarraySum(int[] nums, int k) {
3        long sum = 0;
4        long max = 0;
5        HashMap<Integer, Integer> map = new HashMap<>();
6        for(int i = 0; i < nums.length; i++) {
7            sum += nums[i];
8            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
9            if(i >= k) {
10                sum -= nums[i-k];
11                map.put(nums[i-k], map.get(nums[i-k]) - 1);
12                if(map.get(nums[i-k]) == 0) {
13                    map.remove(nums[i-k]);
14                }
15            }
16            if(i >= k-1 && map.size() == k) {
17                max = Math.max(max, sum);
18            }
19        }
20        return max;
21    }
22}
23