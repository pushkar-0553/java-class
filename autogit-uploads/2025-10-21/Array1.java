import java.util.*;
class Arrar1{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int l=sc.nextInt();
        int arr[]=new int[l];
        for(int i=0;i<l;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<l;i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}