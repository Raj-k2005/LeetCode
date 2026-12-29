// Title: Maximum Sum of Distinct Subarrays With Length K
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/

import java.util.*;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        int n = nums.length;
        long winSum = 0;
        long maxAns = 0;

        HashSet<Integer> set = new HashSet<>();

        int left = 0;

        for (int right = 0; right < n; right++) {

            while (set.contains(nums[right])) {
                set.remove(nums[left]);
                winSum -= nums[left];
                left++;
            }
