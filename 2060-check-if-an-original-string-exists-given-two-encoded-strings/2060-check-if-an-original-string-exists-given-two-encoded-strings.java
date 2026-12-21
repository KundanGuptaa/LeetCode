class Solution {
    private boolean[][][] visited;
    private String s1;
    private String s2;
    private int n1;
    private int n2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.visited = new boolean[n1 + 1][n2 + 1][2000];
        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        if (visited[i][j][diff + 1000]) {
            return false;
        }
        visited[i][j][diff + 1000] = true;
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return true;
                }
            }
            return false;
        }
        if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return true;
                }
            }
            return false;
        }
        if (diff == 0) {
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                return dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            if (j < n2) {
                return dfs(i, j + 1, diff - 1);
            }
        } else {
            if (i < n1) {
                return dfs(i + 1, j, diff + 1);
            }
        }

        return false;
    }
}