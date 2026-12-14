// Date: 13-12-2026
// Problem title: 1844. Replace All Digits with Characters
// Problem link: https://leetcode.com/problems/replace-all-digits-with-characters

public class ReplaceAllDigitswithChar {

    // Approach 1: here we are using char array to replace the digits with the corresponding character
    // class Solution {
    //     public String replaceDigits(String s) {
    //         char[] t = s.toCharArray();
    //         for (int i = 0; i < t.length; i++) {
    //             if (t[i] < 65) {
    //                 t[i] = (char) (t[i - 1] + t[i] - 48);
    //             }
    //         }
    //         return new String(t);
    //     }
    // }


    // Approach 2: here we are using StringBuilder to replace the digits with the corresponding character
    class Solution {
        public String replaceDigits(String s) {
            StringBuilder st = new StringBuilder(s);

            for (int i = 1; i < s.length(); i += 2) {
                int ch = s.charAt(i - 1) - 'a';
                int digit = s.charAt(i) - '0';
                st.setCharAt(i, (char) (s.charAt(i - 1) + digit));

            }
            return st.toString();
        }
    }
}
