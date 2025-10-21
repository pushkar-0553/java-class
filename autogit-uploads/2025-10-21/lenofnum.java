import java.util.*;
class lenofnum {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number:");
        int n1=sc.nextInt();
        int i=0;
        while (n1 != 0) {
            i++;
            n1 = n1 / 10;}
        System.out.println("Length:"+i);
        sc.close();
}}
