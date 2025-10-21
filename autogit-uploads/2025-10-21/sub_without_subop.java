import java.util.*;
public class sub_without_subop {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int n1=sc.nextInt();
        int n2=sc.nextInt();

       int a=n1+~n2+1;
       System.out.println(" Answer:"+a );
        sc.close();
}}
