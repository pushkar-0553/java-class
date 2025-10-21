import java.util.*;

class reverseofnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x, s = 0;
        System.out.println("Enter a number");
        int n = sc.nextInt();
        while (n != 0) {
            x = n % 10;
            s = (s * 10) + x;
            n = n / 10;
        }
        System.out.println("Reverse number:" + s);
        sc.close();
    }
}