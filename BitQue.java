public class BitQue {
    public static int clearLastIbit(int n, int i){
        int bitmask = (~0)<<i;
        return n & bitmask;
    }
    public static int clearRangeofBits(int n, int start, int end){
        int a = ((~0)<<end+1);
        int b =(1<<start) -1;
        int bitmask = a | b;
        return n & bitmask;
    }
    public static boolean ispowerof2(int n){
        return (n & (n-1)) == 0;
    }
    public static int countSetbits(int n){
        int count =0;
        while(n>0){
            if((n&1)==0 ){
               count++; 
            }
            n = n >> 1;
        }
        return count;
    }
    public static int fastExpo(int a , int n){
        int ans = 1;
        while(n>0){
            if((n & 1) != 0){
                ans = ans * a;
            }
            a *= a;
            n = n>>1;
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(clearLastIbit(15, 2)); //1111 (15)-> 1100 (12)
        System.out.println(clearLastIbit(39, 2)); //100111 (39)-> 100100 (36)
        System.out.println(clearLastIbit(39, 3)); //100111 (39)-> 100000 (32)

        System.out.println(clearRangeofBits(255, 2,4));

        System.out.println(ispowerof2(18));
        System.out.println(ispowerof2(16));

        System.out.println(countSetbits(10)); //setbit = 1010  setbit count= 2

        System.out.println(fastExpo(2,5)); //32
    }
}
