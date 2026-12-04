public class Friends {
    public static int friendsPaired(int n){
        if( n == 0 || n == 1 ||  n == 2 ){
            return n;
        }

        return friendsPaired(n-1) + (n-1) * friendsPaired(n-2); //compact way to write a rescursion 

    
        // int fn_1 = friendsPaired(n-1); //single

        // int fn_2 = (n-1) * friendsPaired(n-2); //paired

        // int totalWays = fn_1 + fn_2;

        // return totalWays;

    }
    public static void main(String args []){
        System.out.print("Friends can be paired with no. of ways : " + friendsPaired(3));
    }
}
