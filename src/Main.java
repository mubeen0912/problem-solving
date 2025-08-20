import java.util.Arrays;

class Main{
    public static void main(String[] args) {
        int nums1[]={1,2,3,0,0,0};
        int nums2[]={2,4,6};
        int m=3;
        int n=3;
        int arr[]=new int[m+n];
        for(int i=0;i<m;i++){
            arr[i]=nums1[i];
        }
        for(int i=0;i<n;i++){
            arr[m]=nums2[i];
            m++;
        }
        Arrays.sort(arr);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}