/*
  Subsets of a String (Backtracking / Include-Exclude Recursion)
  Time Complexity: O(2^n)
  Space Complexity: O(n) recursion stack
 */
public class Backtrack {

    public static void findSubset(String str, String sub, int i) {
        // Base case: processed all characters
        if (i == str.length()) {
            if (sub.length() == 0) {
                System.out.println("null");
            } else {
                System.out.println(sub);
            }
            return;
        }

        // Choice Yes: Include current character
        findSubset(str, sub + str.charAt(i), i + 1);

        // Choice No: Exclude current character (backtrack to original state)
        findSubset(str, sub, i + 1);
    }

    public static void main(String[] args) {
        String str = "abc";
        findSubset(str, "", 0);
    }
}