import java.util.*;
class vowel{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter String:");
        String st=sc.next();
        char ch;
        int c=0;
        for(int i=0;i<st.length();i++){
        ch=st.charAt(i);
            if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'||ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            c++;
        }
        System.out.print("The no of vowels in a string:"+c);
        sc.close();
        
    }
}