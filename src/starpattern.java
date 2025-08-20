import java.util.Scanner;

public class starpattern {
    public static void main(String[] args) {
        System.out.println("enter thr nummber of lines :");
        Scanner scan = new Scanner(System.in);
          int numberoflines = scan.nextInt();
        int row , column = 0;

        for(row=numberoflines;row>0;row--){
            for(column=0;column<row;column++){
                System.out.print("*");

            }
            System.out.println("");
        }

    }
}
