import java.util.*;

class dtobinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x,i=0;
        int ar[]=new int[5];
        System.out.println("Enter a number");
        int n = sc.nextInt();
        while (n != 0) {
            x = n % 2;
            
            n = n / 2;
           ar[i]=x;
           i++;
        }
        for(int j=i-1;j>=0;j--){
        System.out.print(ar[j]);}
        sc.close();
    }
}