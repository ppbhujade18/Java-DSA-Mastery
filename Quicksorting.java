public class Quicksorting{
    // Quick Sort (Divide & Conquer)
    // Average Time: O(n log n), Worst Time: O(n^2) when pivot is always smallest/largest
    // Space: O(log n) recursion stack

    public static void printarr(int nums[]){
        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    public static void quicksort(int nums[], int si, int ei){
        if(si >= ei){
            return;
        }

        int pIdx = partition(nums, si, ei); // Pivot placed at its correct sorted position

        quicksort(nums, si, pIdx -1);  // Sort left part
        quicksort(nums, pIdx+1, ei); // Sort right part
    }

    public static int partition(int nums[], int si, int ei){

        // Lomuto Partition: chooses last element as pivot
        int pivot = nums[ei];
        int i = si-1;
        
        for(int j =si;j<ei;j++ ){
            if(nums[j] <= pivot){
                i++;
                // Swap nums[i] and nums[j] to move smaller element left

                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] =  temp;
            }
        }

        i++;
        //swapping for position of pivot index then partition done

        int temp = pivot;
        nums[ei] = nums[i];
        nums[i] = temp;
        return i;  // Return pivot's final index
    }
    public static void main(String[] args) {
        int nums[] ={6,3,9,8,2,5,1};

        quicksort(nums, 0, nums.length-1);

        printarr(nums);
    }
}