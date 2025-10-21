import java.util.*;
class minmaxarr{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int l=sc.nextInt();
        int arr[]=new int[l];
        for(int i=0;i<l;i++){
            arr[i]=sc.nextInt();
        }
        for (int i=0;i<l; i++)   
            {  
            for (int j = i + 1; j <l; j++)   
            {  
            int tmp = 0;  
            if (arr[i] > arr[j])   
            {  
            tmp = arr[i];  
            arr[i] = arr[j];  
            arr[j] = tmp;}}}
       System.out.print("The min value is "+arr[0]+" and the max value is "+arr[l-1]);
        sc.close();
    
} }
    

