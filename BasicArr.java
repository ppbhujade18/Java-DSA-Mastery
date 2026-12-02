public class BasicArr {
    public static boolean issorted(int arr[], int i){ //check array is sorted or not?
        if(i == arr.length-1){  // Base case: if we reach the last element, the array is sorted 
            return true;
        }
        if(arr[i]> arr[i+1]){ // If current element is greater than the next, it's not sorted
            return false;
        }

        return issorted(arr, i+1);
    }
    public static int firstOccurence(int arr1[], int key, int i){
        if(i == arr1.length){ // Base case: reached end of array without finding key
            return -1;
        }
        if (arr1[i] == key) {
            return i;
        }
        return firstOccurence(arr1, key, i+1);
    }
    public static int lastOccurence(int arr1[], int key, int i){
        if(i == arr1.length){
            return -1;
        }

        int isfound = lastOccurence(arr1, key, i+1); // Recursively search the rest of the array first
        if(isfound == -1 && arr1[i] == key){
            return i;
        }
        return isfound;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        int arr1 [] = {8,4,5,3,2,1,8,5,9,5,6,5,2}; // array
        int key = 5;
        System.out.println(issorted(arr, 0));

        System.out.println(firstOccurence(arr, key, 0)); //print first occurence key in the array
        System.out.println(lastOccurence(arr1, key,0)); // print last occurence key in the array


    }
}
