import java.util.*;
class suminarr{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of array:");
        int l=sc.nextInt();
        int arr[]=new int[l];
        int s=0,e=0,o=0;
        for(int i=0;i<l;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<l;i++){
            if(arr[i]%2==0){
                e=e+arr[i];
            }
            else{
                o=o+arr[i];
            }
            s=s+arr[i];
        }

        System.out.println("Total is:"+s);
        System.out.println("sum of even:"+e);
        System.out.println("sum of odd:"+o);
        sc.close();
    }
}