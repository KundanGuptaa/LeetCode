class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);
        long totalAppeals = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            long leftChoices = i - lastPos[c];
            long rightChoices = n - i;

            totalAppeals += leftChoices * rightChoices;
            lastPos[c] = i;
        }
        return totalAppeals;
    }
}