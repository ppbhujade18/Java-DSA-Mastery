public class BitOperations {
    public static void evenOrodd(int n){
        int bitmask = 1;
        if ((n & bitmask)== 0) {
            System.out.println(n +" is even");
        }else{
            System.out.println(n +" is odd");
        }
    }
    public static int getIthbit(int n, int i){
        int bitmask = 1<<i;
        // get ith bit ,i = 3,  (0 0 0 1 1 1 1) N=15
        //                      (6 5 4 3 2 1 0) index

        //0000001 << 3 = 0001000 
        //0001111  & 0001000  = (0001000) , ith bit is 1
        if ((n & bitmask) == 0) {
            return 0;
        }else{
            return 1;
        }
    }
    public static int setIthbit(int n, int i){
        int bitmask = 1<<i;
        // get ith bit ,i = 2,  (1 0 1 0) //10
        //                      (3 2 1 0) index
        //0001 << 2 == 0100
        // 1010 | 0100  = (1 1 1 0) , now ith bit is 1
        //                (8 4 2 1) = in decimal = 8 + 4 + 2 = 14

        return n| bitmask;
    }

    public static int clearIthbit(int n, int i){
        // clear ith means if ith bit is 1 then clear ith bit and it remains zero 
        // get ith bit ,i = 3,  (1 0 1 0) //10
        //                      (3 2 1 0) index

        //n=10, i =3, ~(1<<3) = 0001<<3 = ~(1000) =(0111)
        // 1010 & 0111  = (0 0 1 0) ,now ith bit is zero
        //                (8 4 2 1) = in decimal = 2

        int bitmask = ~(1<<i);
        return n & bitmask;
    }
    public static int updatevalIth(int n, int i, int newbit){
        // if(newbit == 0){
        //     return clearIthbit(n, i);
        // }else{
        //     return setIthbit(n, i);
        // }
        n =clearIthbit(n, i);
        int bitmask = newbit << i;
        return n|bitmask; 
    }
    public static void main(String[] args) {
        evenorodd(10);
        evenorodd(5);
        evenorodd(7);

        
        System.out.println(getIthbit(15, 5));
        System.out.println(setIthbit(10, 2));
        System.out.println(clearIthbit(10, 3));
        System.out.println("updated "+ updatevalIth(10, 0, 1)); //1 0 1 0, index = 0 , newbit = 1
        //                                                      index         (3 2 1 0) , ans = (1011) =8 + 0 + 2 +1 = 11

        System.out.println("updated "+ updatevalIth(10, 3, 0)); //1 0 1 0, index = 3 , newbit = 0
        //                                                        index      (3 2 1 0) , ans = (0010) = 0+0+2+0 =2
    }
}
