import java.util.*;
class mul2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
    int i=1,s=0;
        while(i<=500){
        if(i%3==0 || i%5==0){
           s=s+i;
          
        }i++;
    }
    System.out.print(s+" ");
    sc.close();
    }
}