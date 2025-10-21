import java.util.*;
class mul{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
    int n=sc.nextInt();
    int i=0;
        while(i<=100){
        if(i%n==0){
          System.out.print(i+" ");
        }i=i+n;
    }
    sc.close();
    }
}