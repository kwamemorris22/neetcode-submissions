public class Solution {
    public java.util.List<java.util.List<String>> groupAnagrams(String[] strs) {
        java.util.Map<String, java.util.List<String>> groups = new java.util.HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            java.util.Arrays.sort(chars);
            String key = new String(chars);

            if (!groups.containsKey(key)) {
                groups.put(key, new java.util.ArrayList<>());
            }
            groups.get(key).add(s);
        }

        return new java.util.ArrayList<>(groups.values());
    }
}
