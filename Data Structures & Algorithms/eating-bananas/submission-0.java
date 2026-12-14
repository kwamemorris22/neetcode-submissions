public class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            long hours = 0;
            for (int pile : piles) {
                // ceiling division: hours needed for this pile at speed mid
                hours += (pile + mid - 1) / mid;
            }

            if (hours <= h) {
                // fast enough, so try a slower speed
                right = mid;
            } else {
                // too slow, so a faster speed is required
                left = mid + 1;
            }
        }

        return left;
    }
}