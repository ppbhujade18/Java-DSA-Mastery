public class Power{
    public static int powerOf_X(int base, int pow){ 
        if(pow == 0){ // Base case: anything to the power of 0 is 1
            return 1;
        }
        int pXn = base * powerOf_X(base, pow-1);
        return pXn;

    }
    public static int fastpowerOf_X(int base, int pow){
        if (pow == 0) {
            return 1;
        }
        int halfPow = fastpowerOf_X(base, pow/2);
        int halfPow2 = halfPow * halfPow; 
        if (pow %2 != 0) {
            halfPow2 = base * halfPow2; 
        }
        return halfPow2;
    }
    public static void main(String[] args) {
        int base = 2 ;
        int pow = 10;
        System.out.println(powerOf_X(base, pow)); // time complexity = O(n)
        System.out.println(fastpowerOf_X(base, pow)); // optimized version x to the power n time complexity = O (log n) 

    }
}