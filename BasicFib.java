public class BasicFib {
    public static int fiboNum(int n){
        if(n == 0 || n == 1 ){
            return n;
        }

        int fibN_1 = fiboNum(n-1);
        int fibN_2 = fiboNum(n-2);
        int fibN = fibN_1 + fibN_2;  // time complexity O(2^n) and Space Complexity O(n)

        return fibN;
    }
    public static void main(String[] args) {
        System.out.println(fiboNum(5));
        System.out.println(fiboNum(6));
        System.out.println(fiboNum(7));
        
    }
}
