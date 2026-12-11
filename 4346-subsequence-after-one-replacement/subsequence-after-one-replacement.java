class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if (s.length() > t.length()) {
            return false;
        }
//ye yaha prr hmm same aur replace ko follow krenge
        int same = 0;
        int replace = 0;

        for (int j = 0; j < t.length() && replace < s.length(); j++) {
            char current = t.charAt(j);

            if (s.charAt(replace) == current) {
                replace++;
            }
            replace = Math.max(replace, same + 1);

            if (s.charAt(same) == current) {
                same++;
            }
        }

        return replace == s.length();
    }
}