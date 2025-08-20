import java.util.Scanner;

public class reversenumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int givennumber = scan.nextInt();

       // int givennumber = 345;
        int reversenumber = 0;
        while (givennumber != 0) {
            reversenumber = givennumber % 10;
            givennumber = givennumber / 10;
            System.out.println(reversenumber);

        }
    }
}
