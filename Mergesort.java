public class Mergesort {
    public static int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length-1);
        return nums;
    }
    public static void mergeSort(int nums[], int si, int ei){
        int mid = si+ (ei-si)/2;

        if(si>=ei){
            return;
        }

        mergeSort(nums, si, mid);
        mergeSort(nums, mid+1, ei);
        merge(nums, si, mid, ei);
    }

    public static void merge(int nums[], int si, int mid, int ei){
        int temp [] = new int[ei-si+1];
        int i=si;
        int j= mid+1;
        int k=0;

        while(i<=mid && j<=ei){
            if(nums[i]< nums[j]){
                temp[k] = nums[i];
                i++; k++;
            }else{
                temp[k] = nums[j];
                j++; k++;
            }
        }

        while(i<= mid){
            temp[k++] = nums[i++];
        }

        while(j<=ei){
            temp[k++] =nums[j++];
        }

        for(int c =si; c<=ei; c++){
            nums[c] = temp[c-si];
        }
    }

    public static void main(String[] args) {
        int nums [] = {6,3,9,5,2,8};
        System.out.println(sortArray(nums));
    }
}