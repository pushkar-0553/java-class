import java.util.*;
class amstrong {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number:");
    int n=sc.nextInt();
    int m,n1,s=0;
    double x,i=0.0;
    m=n;n1=n;
    while (n1 != 0) {
        i++;
        n1 = n1 / 10;}
    while(n!=0){
    x=n%10;
    s=s+(int)(Math.pow(x,i));
    n=n/10;}
    if(m==s) System.out.println("Given number is a amstrong");
else System.out.println("Given number is not a amstrong");
    sc.close();
    }
}



