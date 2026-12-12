class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        String larger, smaller;
        if (text1.length() >= text2.length()) {
            larger = text1;
            smaller = text2;
        } else {
            larger = text2;
            smaller = text1;
        }

        int[] dp = new int[smaller.length() + 1];

        for (int i = 0; i < larger.length(); i++) {
            int prev = 0;
            for (int j = 0; j < smaller.length(); j++) {
                int temp = dp[j + 1];
                if (larger.charAt(i) == smaller.charAt(j)) {
                    dp[j + 1] = prev + 1;
                } else {
                    dp[j + 1] = Math.max(dp[j + 1], dp[j]);
                }
                prev = temp;
            }
        }

        return dp[smaller.length()];
    }
}
