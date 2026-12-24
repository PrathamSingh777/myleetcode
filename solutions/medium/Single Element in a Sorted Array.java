// Title: Single Element in a Sorted Array
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/single-element-in-a-sorted-array/

class Solution {
    public int singleNonDuplicate(int[] nums) {
        
HashMap<Integer , Integer > map = new HashMap<>();
int ans =0;
for(int i=0; i<nums.length; i++){

}
for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

    if (entry.getValue() == 1) {
        ans = entry.getKey();
    }
}

return ans;
    }
}
