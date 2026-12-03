class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int k=0;
        int[] unique = new int[nums1.length>nums2.length ? nums2.length : nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    boolean found = false;
                    for (int x = 0; x < k; x++) {
                        if (unique[x] == nums1[i]) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        unique[k++] = nums1[i];
                    }
                    break;
                }
            }
        }
        return Arrays.copyOf(unique, k);
    }
}