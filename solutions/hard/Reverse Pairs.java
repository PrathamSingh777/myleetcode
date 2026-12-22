// Title: Reverse Pairs
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/reverse-pairs/


            while (j <= high && (long) nums[i] > 2L * nums[j]) {
                j++;
            }

            count += j - (mid + 1);
        count += mergeSort(nums, mid + 1, high);

        // Count reverse pairs
        int j = mid + 1;

        for (int i = low; i <= mid; i++) {

        int mid = low + (high - low) / 2;

        int count = 0;

        count += mergeSort(nums, low, mid);
    }

    public int mergeSort(int[] nums, int low, int high) {

        if (low >= high) return 0;
class Solution {

    public int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
