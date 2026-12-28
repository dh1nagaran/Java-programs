class Solution {
    public int addMinimum(String word) {
        int ans = 0;
        int i = 0;

        while (i < word.length()) {
            int count = 1;
            while (i + 1 < word.length() &&
                   word.charAt(i) < word.charAt(i + 1)) {
                count++;
                i++;
            }
            ans += 3 - count;
            i++;
        }

        return ans;
    }
}
