public class RotatedArray{

    // Modified Binary Search on a rotated sorted array.

    // Time: O(log n), Space: O(log n) due to recursion stack.
    public static int search(int nums[], int tar, int si, int ei){

        if (si > ei) {
            return -1;
        }

        int mid = si+ (ei-si)/2;

        if (nums[mid] == tar) { //Case Found 
            return mid;
        }

        if(nums[si] <= nums[mid]){ 
            //Case 1: nums[si] <= nums[mid] -> Left half [si..mid] is sorted.

            if(nums[si] <= tar && tar <= nums[mid]){ // case a: target lies between nums[si] and nums[mid] -> search left

                return search(nums, tar, si, mid-1);

            }else{

                return search(nums, tar, mid+1, ei); // case b: otherwise -> search right
            }
        }
        else{  
            // Case 2: Left half is not sorted -> Right half [mid..ei] is sorted.

            if (nums[mid] <= tar && tar <= nums[ei]) { 

                return search(nums, tar, mid+1, ei); //case c: target lies between nums[mid] and nums[ei] -> search right

            }else{

                return search(nums, tar, si,mid-1); //case d: otherwise -> search left

            }
        }
    }

    public static void main(String[] args) {
        int nums [] = {6,7,0,1,2,4,5};
        int target = 6;
        int tIdx = search(nums, target, 0, nums.length-1);

        if (tIdx == -1) {
            System.out.println("TARGET NOT FOUND");
        }else{
            System.out.println(tIdx);
        }
        
    }
}