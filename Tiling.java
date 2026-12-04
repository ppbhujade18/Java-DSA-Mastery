public class Tiling {
    // given "2 * n" flooe size, tiles size "2 * 1", count no. ways that tiles can be placed within given floor size.
    public static int tiling(int n){
        if(n == 0 || n==1){
            return 1;
        }

        return tiling(n-1) + tiling(n-2);

        // int vert = tiling(n-1);

        // int hori = tiling(n-2);

        // int total_ways = vert + hori;
        // return total_ways;
    }
    public static void main(String[] args) {
        System.out.println(tiling(3));
    }
}
