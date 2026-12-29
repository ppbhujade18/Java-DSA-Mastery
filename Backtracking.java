/*
  Backtracking on Array (State modification and restoration)
 
 Logic:
 1. Assign val to nums[i] and recurse with val + 1.
 2. When recursion reaches end (i == nums.length), print array.
 3. On backtracking (while returning), subtract 2 from nums[i].
  
  Time Complexity: O(n)
  Space Complexity: O(n) recursion stack
 */
public class Backtracking {

    public static void changeArr(int nums[], int i, int val) {
        // Base case: array fully filled
        if (i == nums.length) {
            printArr(nums);
            return;
        }

        // Recursive step: place value
        nums[i] = val;
        changeArr(nums, i + 1, val + 1);

        // Backtracking step: restore/modify state when returning up the stack
        nums[i] = nums[i] - 2;
    }

    public static void printArr(int nums[]) {
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int nums[] = new int[5];
        changeArr(nums, 0, 1);
        printArr(nums);
    }
}