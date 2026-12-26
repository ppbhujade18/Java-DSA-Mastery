import java.util.Arrays;

/*
 LeetCode 455: Assign Cookies (Easy) - Greedy Approach
 
 Logic:
 1. Sort both greed factors (g) and cookie sizes (s) in ascending order.
 2. Use two indices (i for children, j for cookies):
   - If cookie s[j] satisfies child g[i], assign it (res++, i++, j++).
   - Otherwise, the cookie is too small, so skip it (j++).
 3. Return total content children (res).
 
 Time Complexity -> O(n log n + m log m) due to sorting
 Space Complexit -> O(1) auxiliary space (ignoring sort stack)
 */

public class AssignCookies {

    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        
        int i = 0;      // Pointer for children (greed factors)
        int j = 0;      // Pointer for cookies (sizes)
        int res = 0;    // Count of content children

        while (i < g.length && j < s.length) {
            if (s[j] >= g[i]) {
                res++;  // Cookie satisfies child
                i++;    // Move to next child
                j++;    // Move to next cookie
            } else {
                j++;    // Cookie too small, try next cookie
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] g1 = {1, 2, 3};
        int[] s1 = {1, 1};
        System.out.println("Example 1 Output: " + findContentChildren(g1, s1)); // Expected: 1

        int[] g2 = {1, 2};
        int[] s2 = {1, 2, 3};
        System.out.println("Example 2 Output: " + findContentChildren(g2, s2)); // Expected: 2
    }
}