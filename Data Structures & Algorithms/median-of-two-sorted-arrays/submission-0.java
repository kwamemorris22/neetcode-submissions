public class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // always binary search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int half = (m + n + 1) / 2;

        int left = 0;
        int right = m;

        while (left <= right) {
            // i elements come from nums1, j elements from nums2, for the left half
            int i = left + (right - left) / 2;
            int j = half - i;

            int left1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int right1 = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int left2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int right2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            if (left1 <= right2 && left2 <= right1) {
                // correct partition found
                if ((m + n) % 2 == 1) {
                    return Math.max(left1, left2);
                }
                return (Math.max(left1, left2) + Math.min(right1, right2)) / 2.0;
            } else if (left1 > right2) {
                // took too many from nums1
                right = i - 1;
            } else {
                // took too few from nums1
                left = i + 1;
            }
        }

        return 0.0;
    }
}