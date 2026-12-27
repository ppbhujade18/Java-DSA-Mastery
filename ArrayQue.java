/*Given the array nums, for each nums[i] find out how many numbers in the array are smaller than it. 
That is, for each nums[i] you have to count the number of valid j's such that j != i and nums[j] < nums[i].

Return the answer in an array.
Input: nums = [8,1,2,2,3]
Output: [4,0,1,1,3]
Explanation: 
For nums[0]=8 there exist four smaller numbers than it (1, 2, 2 and 3). 
For nums[1]=1 does not exist any smaller number than it.
For nums[2]=2 there exist one smaller number than it (1). 
For nums[3]=2 there exist one smaller number than it (1). 
For nums[4]=3 there exist three smaller numbers than it (1, 2 and 2).
 */

public class ArrayQue {
    public static int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        int count = 0;
        int res [] = new int [n];
        for(int i =0;i<n;i++){
            for(int j=0;j<n;j++){
                if( nums[i] > nums[j]){
                    count++;
                }
            }
            res[i] = count;
            count = 0;
        }
        return res;
    }
    public static void main(String[] args) {
        int nums[] = {8,1,2,2,3};

        int result[] = smallerNumbersThanCurrent(nums);

        for(int i=0;i<result.length;i++){
            System.out.print(result[i] +" ");
        }
        System.out.println();
        
    }
}