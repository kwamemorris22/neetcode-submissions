public class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

        int[] need = new int[128];
        for (int i = 0; i < t.length(); i++) {
            need[t.charAt(i)]++;
        }

        int missing = t.length(); // how many required characters are still not covered
        int left = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            // a positive count means this character is still needed
            if (need[s.charAt(right)] > 0) {
                missing--;
            }
            need[s.charAt(right)]--;

            // window is valid: shrink from the left as far as possible
            while (missing == 0) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }

                need[s.charAt(left)]++;
                if (need[s.charAt(left)] > 0) {
                    missing++;
                }
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}