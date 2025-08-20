import java.util.*;
public class MissingNumber {
    public int missingNumber(int[] nums) {
        int len =nums.length;
        int sum=0;
        for(int i=0;i<len;i++){
            sum+=nums[i];
        }
        return len*(len+1)/2 - sum;

    }
    public static void main(String[] args) {
        MissingNumber obj = new MissingNumber();
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int size=s.nextInt();
        int nums[]=new int[size];
        System.out.println("Enter the value of an array :");
        for(int i=0;i< nums.length;i++){
            nums[i]=s.nextInt();
        }
        int res =obj.missingNumber(nums);
        System.out.println("The missing number is :"+res);
    }
}
