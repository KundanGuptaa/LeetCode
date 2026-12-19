class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int idx = 0;
        for (String word : words) {
            if (idx + word.length() > n) {
                return false;
            }
            for (int i = 0; i < word.length(); i++) {
                if (s.charAt(idx++) != word.charAt(i)) {
                    return false;
                }
            }
            if (idx == n) {
                return true;
            }
        }
        return false;
    }
}