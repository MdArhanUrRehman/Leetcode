
class Solution {

    private boolean isChar(char c) {
        for (int i = 0; i < 26; i++) {
            if (c == (i + 'a')) {
                return true;
            }
        }
        return false;
    }

    public String replaceDigits(String s) {
        int n = s.length();
        char st[] = s.toCharArray();
        char alpha = 'a';

        for (int i = 0; i < n; i++) {

            if (isChar(st[i])) {
                continue;
            } else {
                st[i] = (char) (st[i - 1] + (st[i] - '0'));
            }
        }

        return new String(st);
    }
}
