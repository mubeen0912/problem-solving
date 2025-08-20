import java.util.Scanner;
// ARRAY - LEFT REVERSAL PROGRAM
class ArrayRotation{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n=s.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        System.out.println("The Entered Arry is :");
        for(int i:arr){
            System.out.print(i+" ");
        }
        System.out.println("Enter the number of rotations");
        int rotate = s.nextInt();
        int first;
        for(int i=0;i<rotate;i++){
            first=arr[0];
            for(int j=0;j<arr.length-1;j++){
                arr[j]=arr[j+1];
            }
            arr[arr.length-1] = first;
        }
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}