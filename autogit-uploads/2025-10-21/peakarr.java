import java.util.*;
class peakarr{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int l=sc.nextInt();
        int arr[]=new int[l];
        for(int i=0;i<l;i++){
            arr[i]=sc.nextInt();
        }
        int i;
        for(i=1;i<l-1;i++){
            if(arr[i-1]<arr[i] && arr[i]>arr[i+1]){
                System.out.println(arr[i]);
            }
        }
        sc.close();
    }
}