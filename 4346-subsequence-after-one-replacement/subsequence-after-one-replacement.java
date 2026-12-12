
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        // prefix[i] = earliest position in t
        // after matching s[0...i-1]
        int[] prefix = new int[n + 1];
        prefix[0] = 0;

        for (int i = 0; i < n; i++) {
            int j = prefix[i];

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            prefix[i + 1] = (j == m) ? m + 1 : j + 1;
        }

        // suffix[i] = latest starting position in t
        // needed to match s[i...n-1]
        int[] suffix = new int[n + 1];
        suffix[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            int j = suffix[i + 1] - 1;

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            suffix[i] = (j < 0) ? -1 : j;
        }

        // Try each character as the replacement
        for (int i = 0; i < n; i++) {
            if (prefix[i] <= m - 1 &&
                suffix[i + 1] >= prefix[i] + 1) {
                return true;
            }
        }

        return false;
    }
}
