import java.util.*;
class sunofsquareofdigits {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number:");
    int n=sc.nextInt();
    int x,s=0;

    while(n!=0){
    x=n%10;
    s=s+(x*x);
    n=n/10;}
    System.out.println("The sum of given number is:"+s);
    sc.close();
    }
}



