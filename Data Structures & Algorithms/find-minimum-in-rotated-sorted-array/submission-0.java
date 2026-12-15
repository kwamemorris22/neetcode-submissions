public class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                // the minimum is somewhere to the right of mid
                left = mid + 1;
            } else {
                // mid could be the minimum, so keep it in range
                right = mid;
            }
        }

        return nums[left];
    }
}