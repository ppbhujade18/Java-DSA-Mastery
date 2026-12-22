public class Mergesort {
    public static void printarr(int[] nums){
        for(int i=0; i<nums.length;i++){
            System.out.print(nums[i] + " "); // for print array
        }
        System.out.println();
    }
    public static void mergeSort(int nums[], int si, int ei){
        int mid = si+ (ei-si)/2; //divide 

        if(si>=ei){
            return;
        }

        mergeSort(nums, si, mid); //left part of array
        mergeSort(nums, mid+1, ei); //right part of array
        merge(nums, si, mid, ei); //merged left and right
    }

    public static void merge(int nums[], int si, int mid, int ei){
        int temp [] = new int[ei-si+1]; //temp array
        int i=si;   //iterator for left part
        int j= mid+1; //iterator for right part
        int k=0;  //iterator for temp array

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
        mergeSort(nums, 0, nums.length-1);
        printarr(nums);
    }
} 
