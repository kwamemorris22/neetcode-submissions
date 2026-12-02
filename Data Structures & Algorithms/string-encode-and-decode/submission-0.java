public class Solution {

    public String encode(java.util.List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public java.util.List<String> decode(String str) {
        java.util.List<String> result = new java.util.ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                j++;
            }

            int length = Integer.parseInt(str.substring(i, j));
            i = j + 1;
            result.add(str.substring(i, i + length));
            i += length;
        }

        return result;
    }
}