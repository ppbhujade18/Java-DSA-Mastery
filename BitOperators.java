public class BitOperators {
     // Bitwise operators:
     // & (AND): 1 & 1 = 1, otherwise 0. (5 & 6 = 101 & 110 = 100 = 4)
     // | (OR):  0 | 0 = 0, otherwise 1. (5 | 6 = 101 | 110 = 111 = 7)
     // ^ (XOR): Same bits = 0, different = 1. (5 ^ 6 = 101 ^ 110 = 011 = 3)
     // ~ (NOT): Inverts all bits. (~5 = -6 using two's complement) 
     // << (Left Shift): Shifts bits left, fills 0 on right. (5 << 2 = 20)
    // >> (Right Shift): Shifts bits right. (5 >> 2 = 1)
    public static void main(String[] args) {
        
        System.out.println(5&6);
        
        System.out.println(5|6);
       
        System.out.println(5^6);

        System.out.println(~5);

        System.out.println(5<<2);
        
        System.out.println(5>>2);
    }
}
