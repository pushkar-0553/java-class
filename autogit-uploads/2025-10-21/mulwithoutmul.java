import java.util.*;
public class mulwithoutmul {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int s=0;
        for(int i=0;i<n1;i++){s=s+n2;}
        System.out.println("Multiplication:"+s);
        System.out.println(~10);
        sc.close();
    }
}
