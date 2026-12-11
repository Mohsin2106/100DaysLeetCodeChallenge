
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Match s from left to right
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < m) {
                prefix[i] = j++;
            } else {
                prefix[i] = m;
            }
        }

        // Match s from right to left
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j >= 0) {
                suffix[i] = j--;
            } else {
                suffix[i] = -1;
            }
        }

        // Check if s is already a subsequence
        if (prefix[n - 1] < m) return true;

        // Try replacing each character
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];

            if (right - left > 1) {
                return true;
            }
        }

        return false;
    }
}
