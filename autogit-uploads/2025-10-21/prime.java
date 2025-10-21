import java.util.*;

class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int i, c = 0;
        
        for (i = 1; i <= n; i+=2) {
           if(n%2==0){
               break;
            } 
            if (n % i == 0) {
                c += 1;
            }}
        if (c == 2) {
            System.out.print("Given num is a prime number");
        } else {
            System.out.print("Given num is not a prime number");
        }
        sc.close();
    }
}