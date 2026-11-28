// Title: Permutations
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/permutations/


        // Base case
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (current.contains(nums[i])) {
                continue;
            }

            current.add(nums[i]);

            backtrack(nums, current, result);
                           List<List<Integer>> result) {

    private void backtrack(int[] nums, List<Integer> current,
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), result);
        return result;
    }

class Solution {
    public List<List<Integer>> permute(int[] nums) {
