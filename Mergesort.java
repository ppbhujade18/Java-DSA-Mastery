public class Mergesort {

    public static void printArr(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    // Merge Sort (Divide & Conquer)
    // Time Complexity: O(n log n) in all cases (best, average, worst)
    // Space Complexity: O(n) auxiliary array + O(log n) recursion stack
    // Stable sort: ties favor the left subarray (nums[i] < nums[j])
    public static void mergeSort(int nums[], int si, int ei) {
        // Base case: 0 or 1 element is already sorted
        if (si >= ei) {
            return;
        }

        int mid = si + (ei - si) / 2; // Avoids integer overflow

        // Divide: recursively sort left and right halves
        mergeSort(nums, si, mid);
        mergeSort(nums, mid + 1, ei);

        // Conquer: merge the two sorted halves
        merge(nums, si, mid, ei);
    }

    public static void merge(int nums[], int si, int mid, int ei) {
        int temp[] = new int[ei - si + 1];

        int i = si;       // Pointer for left sorted half [si..mid]
        int j = mid + 1;  // Pointer for right sorted half [mid+1..ei]
        int k = 0;        // Pointer for temp array

        // Compare elements from both halves and pick the smaller one
        while (i <= mid && j <= ei) {
            if (nums[i] < nums[j]) { // '<' preserves stability
                temp[k] = nums[i];
                i++;
                k++;
            } else {
                temp[k] = nums[j];
                j++;
                k++;
            }
        }

        // Copy remaining elements from left half, if any
        while (i <= mid) {
            temp[k++] = nums[i++];
        }

        // Copy remaining elements from right half, if any
        while (j <= ei) {
            temp[k++] = nums[j++];
        }

        // Copy merged result back into original array at correct positions
        for (int c = si; c <= ei; c++) {
            nums[c] = temp[c - si];
        }
    }

    public static void main(String[] args) {
        int nums[] = {6, 3, 9, 5, 2, 8};
        mergeSort(nums, 0, nums.length - 1);
        printArr(nums);
    }
}
