////Binary String problem - print all possible binary Strings of size n Without consecutive Zeros
public class BinaryStr{

    public static void printbin(int n, int lastplace, String str){
        if (n == 0) {
            System.out.println(str);
            return;
        }
        printbin(n-1, 0, str+"1");
        if (lastplace == 0) {
            printbin(n-1, 1, str+"0");
        }
    }

    public static void main(String[] args) {

        System.out.println("printed without consecutive  zero :");
        printbin(3, 0, "");
    }
}