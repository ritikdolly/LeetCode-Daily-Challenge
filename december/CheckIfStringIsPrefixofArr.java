// Date: 19-12-2026
//problem titles: 1961. Check If String Is a Prefix of Array
// Problem link: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/description/?envType=daily-question&envId=2026-12-19

public class CheckIfStringIsPrefixofArr {

// Approach 1: Using StringBuilder to check if the string is a prefix of the array
    // class Solution {
    //     public boolean isPrefixString(String s, String[] words) {

    //         StringBuilder str = new StringBuilder();

    //         for (String word : words) {
    //             str.append(word);

    //             if (str.toString().equals(s)) {
    //                 return true;
    //             }

    //             if (str.length() >= s.length()) {
    //                 return false;
    //             }
    //         }

    //         return false;
    //     }
    // }

    // Approach 2: Using two pointers to check if the string is a prefix of the array
    class Solution {
        public boolean isPrefixString(String s, String[] words) {

            int index = 0;

            for (String word : words) {

                for (int i = 0; i < word.length(); i++) {

                    if (index >= s.length() || s.charAt(index) != word.charAt(i)) {
                        return false;
                    }

                    index++;
                }

                if (index == s.length()) {
                    return true;
                }
            }

            return false;
        }
    }

    public static void main(String[] args) {
        CheckIfStringIsPrefixofArr solution = new CheckIfStringIsPrefixofArr();
        Solution innerSolution = solution.new Solution();

        String s = "iloveleetcode";
        String[] words = {"i", "love", "leetcode", "apples"};

        boolean result = innerSolution.isPrefixString(s, words);
        System.out.println(result); // Output: true
    }
}
