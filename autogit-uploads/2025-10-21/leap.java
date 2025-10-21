import java.util.*;
class leap{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int y;
        System.out.println("Enter Year:");
        y=sc.nextInt();
        if(y%4==0 && y%100!=0){
            System.out.println("Given year is a Leap year");
        }
        else if(y%100==0 && y%400==0){
            System.out.println("Given year is a Leap year");
        }
        else{
            System.out.println("Not a leap year");
        }
        sc.close();
    }
}