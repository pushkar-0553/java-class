import java.util.*;
class revwithswap{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int l=sc.nextInt();
        int arr[]=new int[l];
        for(int i=0;i<l;i++){
            arr[i]=sc.nextInt();
        }
        int t=0,i;
        int test[]=new int[l];
        for(i=0;i<l;i++){
          test[t]=Math.abs((arr[i]+arr[l-(i+1)])-arr[i]);
          t++;
        }
        for(i=0;i<l;i++){
            System.out.print(test[i]+" ");
        }
        
sc.close();
    }
}