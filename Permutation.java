/*
 String Permutations (Enumeration Backtracking)
 
 Logic:
 1. Fix one character at index i and append it to 'ans'.
 2. Remove that character from 'str' to form 'NewStr':
    NewStr = str.substring(0, i) + str.substring(i + 1)
 3. Recurse until str is empty means hits the (base case), then print ans.
 * 
 Time Complexity: O(n * n!)
 - There are n! permutations, and substring/concatenation takes O(n) per call.
 * 
 Space Complexity: O(n) recursion stack depth (plus O(n) string copies per level).
 */
public class Permutation {

    public static void findPermutation(String str, String ans) {
        // Base case: all characters have been placed and print ans
        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }

        // Recursion: choose each character as the next character in permutation
        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);

            // Remove curr from str (state modification for next level)
            String NewStr = str.substring(0, i) + str.substring(i + 1);

            // Recurse with remaining string and current answer prefix
            findPermutation(NewStr, ans + curr);
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        findPermutation(str, "");
    }
}