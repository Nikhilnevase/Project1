class Solution {
    public static String LongestSubString(String S) {
        int n = S.length();
        if (n < 2) return S;

        String result = "";

        for (int i = 0; i < n; i++) {

            // Odd-length palindromes – expand around i
            int left = i, right = i;
            while (left >= 0 && right < n && S.charAt(left) == S.charAt(right)) {
                if (right - left + 1 > result.length()) {
                    result = S.substring(left, right + 1);
                }
                left--;
                right++;
            }

            // Even-length palindromes – expand around i and i+1
            left = i; 
            right = i + 1;
            while (left >= 0 && right < n && S.charAt(left) == S.charAt(right)) {
                if (right - left + 1 > result.length()) {
                    result = S.substring(left, right + 1);
                }
                left--;
                right++;
            }
        }

        return result;
    }
}

class Main {
    public static void main(String[] args) {
        String s = "babad";
        String str = Solution.LongestSubString(s);
        System.out.println(str);  // Output: mom
    }
}