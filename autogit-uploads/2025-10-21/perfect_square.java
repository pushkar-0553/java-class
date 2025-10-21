import java.util.*;
public class perfect_square {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number until where you want:");
        int l=sc.nextInt();
        int n=0,i=1,c=0;

        while(n<l){
            n=i*i;
            c++;
            i++;
            System.out.print(n+" ");
            
            
        }
        System.out.println("There are "+c+" numbers from 1 to "+l);
sc.close();    }
}
