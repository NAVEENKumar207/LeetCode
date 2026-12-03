class Solution {
    public int majorityElement(int[] nums) {
        int majority = 0;
        int count = 0;
        int i = 0;
        while (i < nums.length) {
            if (count == 0) {
                majority = nums[i];
            }
            if (nums[i] == majority) {
                count++;
            } else {
                count--;
            }
            i++;
        }
        return majority;
    }
}
