import java.util.*;
class min{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int l=sc.nextInt();
        int arr[]=new int[l];
        int i;
        for(i=0;i<l;i++){
            arr[i]=sc.nextInt();
        }

       int min=arr[0],max=arr[1];
       for(i=0;i<l;i++){
        if(min<=arr[i]){
            max=arr[i];
        }
        else{
            min=arr[i];
        }
       }
       System.out.print("The min value is "+min+" and the max value is "+max);
        sc.close();
    
} }
    

