import java.util.*;
class array2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int l=sc.nextInt();
        int arr[]=new int[l];
        int arr1[]=new int[l];
        int j=0,k=1;
        for(int i=0;i<l;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<l;i++){
            if(arr[i]!=0){
                arr1[j]=arr[i];j++;}
            else{
                arr1[l-k]=arr[i];k++;}
        }
        for(int i=0;i<l;i++){
            System.out.print(arr1[i]+" ");
        }sc.close();}}