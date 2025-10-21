import java.util.*;
class mul7{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
    int i=0,s=0;
        while(i<=50){
        if(i%7==0){
           s=s+(i*i);
          
        }i=i+7;
    }
    System.out.print(s+" ");
    sc.close();
    }
}