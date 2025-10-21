import java.util.*;
class palin{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x,s=0;
System.out.println("Enter a number");
int n=sc.nextInt();
int m=n;
while(n!=0){
    x=n%10;
    s=(s*10)+x;
    n=n/10;
}
if(m==s) System.out.println("Given number is a palindrome");
else System.out.println("Given number is not a palindrome");
sc.close();
    }
}