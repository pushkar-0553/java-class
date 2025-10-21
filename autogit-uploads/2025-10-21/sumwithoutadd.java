import java.util.*;
class sumwithoutadd{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int i=0,j;
        for(j=1;j<=n1;j++){ i++;}
        for(j=1;j<=n2;j++){ i++;}
        System.out.println(i);
        sc.close();
       
        /*approach one
        for(i=0;i<=n2;i++){
         * n1++;
        } 
         approach 2
         a=a-(-b);
        
        
        */
    }
}
