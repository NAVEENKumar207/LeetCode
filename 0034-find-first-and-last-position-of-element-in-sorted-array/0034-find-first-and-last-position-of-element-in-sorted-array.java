class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int minindex = -1;
        int maxindex = -1;
        int left = 0, right = nums.length - 1;
        int[] index = new int[2];
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                minindex = mid;
                right = mid - 1;
            } 
            else if (nums[mid] < target) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }
        left = 0;
        right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                maxindex = mid;
                left = mid + 1;
            } 
            else if (nums[mid] < target) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }
        index[0] = minindex;
        index[1] = maxindex;
        return index;
    }
}