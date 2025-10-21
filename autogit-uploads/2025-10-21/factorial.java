import java.util.*;
class factorial{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int p=1,i;
System.out.print("Enter a number:");
int n=sc.nextInt();
for(i=1;i<=n;i++){
p=p*i;
}
System.out.println("The factorial of given number:"+p);
sc.close();
}
}