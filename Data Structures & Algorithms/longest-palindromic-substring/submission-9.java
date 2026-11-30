class Solution {
    public String longestPalindrome(String s) {
        int resLen = 0;
        int resIndx = 0;

        for (int i = 0; i < s.length(); i++) {
            int l = i;
            int r = i;

            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > resLen) {
                    resLen = r - l + 1;
                    resIndx = l;
                }

                r++;
                l--;
            }
        
            l = i;
            r = i + 1;

            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > resLen) {
                    resLen = r - l + 1;
                    resIndx = l;
                }

                r++;
                l--;
            }
        }
        return s.substring(resIndx, resIndx + resLen);
    }
}
