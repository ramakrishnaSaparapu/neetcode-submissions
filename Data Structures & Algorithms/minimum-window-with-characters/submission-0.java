class Solution {
    public String minWindow(String s, String t) {
        if (t.isEmpty() || t.length() > s.length()) {
            return "";
        }

        int[] tCount = new int[128];
        int[] windowCount = new int[128];
        int requiredUniqueChars = 0;

        // 1. Count frequencies in t and find how many unique characters we need
        for (char c : t.toCharArray()) {
            if (tCount[c] == 0) {
                requiredUniqueChars++;
            }
            tCount[c]++;
        }

        int l = 0;
        int formed = 0; // Tracks how many unique chars meet the target frequency
        int minLen = Integer.MAX_VALUE;
        int minStart = 0;

        // 2. Expand the window with r
        for (int r = 0; r < s.length(); r++) {
            char rightChar = s.charAt(r);
            windowCount[rightChar]++;

            // Only increment 'formed' at the exact moment the requirement is met
            if (tCount[rightChar] > 0 && windowCount[rightChar] == tCount[rightChar]) {
                formed++;
            }

            // 3. Shrink the window from the left while it remains valid
            while (l <= r && formed == requiredUniqueChars) {
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    minStart = l;
                }

                char leftChar = s.charAt(l);
                windowCount[leftChar]--;

                // If removing leftChar drops its count below what t needs, window becomes invalid
                if (tCount[leftChar] > 0 && windowCount[leftChar] < tCount[leftChar]) {
                    formed--;
                }
                l++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}