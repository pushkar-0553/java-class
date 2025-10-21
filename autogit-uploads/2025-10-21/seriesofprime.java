import java.util.*;

class seriesofprime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int n1 = sc.nextInt();
        System.out.println("Enter second number");
        int n2 = sc.nextInt();
        int i, j, c;
        for (j = n1; j <= n2; j += j % 2 + 1) {
            c = 0;
            for (i = 1; i <= j; i += 2) {
                if (j % 2 == 0) {
                    break;
                }
                if (j % i == 0) {
                    c += 1;
                }
            }
            if (c == 2) {
                System.out.print(j + " ");
            }

        }
        sc.close();
    }
}
