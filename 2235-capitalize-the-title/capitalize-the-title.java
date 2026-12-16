class Solution {
    public String capitalizeTitle(String title) {
        StringBuilder ans = new StringBuilder(title.length());
        int start = 0;
        for (int i = 0; i <= title.length(); i++) {
            if (i == title.length() || title.charAt(i) == ' ') {
                int len = i - start;
                for (int j = start; j < i; j++) {
                    char ch = title.charAt(j);
                    if (len > 2 && j == start) {
                        ans.append(Character.toUpperCase(ch));
                    } else {
                        ans.append(Character.toLowerCase(ch));
                    }
                }
                if (i < title.length()) {
                    ans.append(' ');
                }
                start = i + 1;
            }
        }
        return ans.toString();
    }
}