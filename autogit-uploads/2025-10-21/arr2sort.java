import java.util.*;
class arr2sort{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int l=sc.nextInt();
        int arr[]=new int[l];
        int test[]=new int[l];
        for(int i=0;i<l;i++){
            arr[i]=sc.nextInt();
        }
        int t=0;
        test[0]=arr[0];
        for(int j=1;j<l;j++){
            
            if(arr[j-1]<arr[j]){
                t++;
                test[t]=arr[j];
            }
            
        }
        for(int i=0;i<l;i++){
            System.out.print(test[i]+" ");
        }
       
        sc.close();
    }
} 
    

