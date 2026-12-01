public class BasicRecursion{

    //recursion  = where a function solves a problem by calling itself on smaller chunks of similar problem until it reaches base case/stopping point
    
    public static void printDec(int n ){
        if(n == 1){
            System.out.print(n + " ");
            return; 
        }
        System.out.print(n + " ");  //print decreasing number

        printDec(n-1);
    }
    public static void printInc(int n){
        if(n == 1){
            System.out.print(n + " "); 
            return;
        }
        printInc(n-1);
        System.out.print(n + " "); // print increasing number
    }
    public static int factorial(int n){
        if(n ==0){
            return 1;
        }
        
        int fn = n * factorial(n-1); // print factorial of  number

        return fn;
    }
    public static int sumofN(int n){
        if(n == 1){
            return 1;
        }
        int fsum = n + sumofN(n-1); //print sum of first natural number
        return fsum;
    }
    public static void main(String[] args) {
        int n = 5;
        printInc(n);
        System.out.println();
        printDec(n);
        System.out.println(factorial(n));;
        System.out.println(sumofN(n));
    }
}