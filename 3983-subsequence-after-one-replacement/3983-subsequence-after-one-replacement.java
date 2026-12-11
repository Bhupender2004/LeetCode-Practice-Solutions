
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();
        int n = t.length();

        if (m > n) {
            return false;
        }

        int withoutReplacement = 0;
        int withReplacement = 0;

        for (int j = 0; j < n; j++) {

            char c = t.charAt(j);
            if (withReplacement < m &&
                s.charAt(withReplacement) == c) {

                withReplacement++;
            }
            withReplacement = Math.max(
                withReplacement,
                withoutReplacement + 1
            );

            if (withoutReplacement < m &&
                s.charAt(withoutReplacement) == c) {

                withoutReplacement++;
            }

            if (withReplacement >= m) {
                return true;
            }
        }

        return false;
    }
}
