// Title: Peak Index in a Mountain Array
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/peak-index-in-a-mountain-array/

class Solution {
    public int peakIndexInMountainArray(int[] arr) {
int n = arr.length;
int[] temp = arr.clone();
for(int i =0; i<n ;i++){


return ans ;
    if(temp[n-1]==arr[i]){
}
        ans=i;
    }
    }
Arrays.sort(temp);

int ans =0;
}
