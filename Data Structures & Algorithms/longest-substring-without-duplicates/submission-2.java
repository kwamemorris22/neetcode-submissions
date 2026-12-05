public class Solution {
    public int lengthOfLongestSubstring(String s) {
        java.util.Set<Character> window = new java.util.HashSet<>();
        int left = 0;
        int best = 0;

        for (int right = 0; right < s.length(); right++) {
            // shrink the window until the new character is no longer a duplicate
            while (window.contains(s.charAt(right))) {
                window.remove(s.charAt(left));
                left++;
            }

            window.add(s.charAt(right));
            best = Math.max(best, right - left + 1);
        }

        return best;
    }
}