class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[] pref = new int[n];
        int[] suff = new int[n];

        Arrays.fill(suff, -1);
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            pref[i] = j;

            if (j < m) {
                j++;
            }
        }
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0)
                break;
            suff[i] = j;
            j--;
        }
        // check how much characters present
        for (int i = 0; i < n; i++) {
            int left = i == 0 ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];

            if (right - left > 1) {
                return true;
            }
        }
        return false;
    }
}