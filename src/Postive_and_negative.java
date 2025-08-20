public class Postive_and_negative {
    public static void main(String[] args) {
        int arr[]={1,2,4,-5,-6,-7};
        for(int i:arr){
            System.out.print(i+" ");
        }
        int even=0;
        int odd=1;
        int len =arr.length;
        System.out.println(len);
        for(int i=0;i<len;i++){
            if(arr[i]>0){
                arr[odd]=arr[i];
                odd+=2;
            }
            else{
                arr[even]=arr[i];
                even+=2;
            }
        }
        for(int i:arr){
            System.out.print(i+" ");
        }

    }
}
