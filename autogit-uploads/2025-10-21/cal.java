import java.util.*;
class cal{
    static int total=0;
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String st;

        System.out.print("Enter the string:");
        st=sc.next();
        char ch;
        int c=0;
        for(int i=1;i<=st.length()-1;i++){
            ch=st.charAt(i);
            if(ch=='/'){
                if(c==0){
                    total=((int)st.charAt(i-1)-'0')/((int)st.charAt(i+1)-'0');
                    c++;}
                    else{
                total=total/((int)st.charAt(i-1)-'0');}


            }
            if(ch=='*'){
                if(c==0){
                    total=((int)st.charAt(i-1)-'0')*((int)st.charAt(i+1)-'0');
                    c++;}
                total=total*((int)st.charAt(i-1)-'0');
            }
            if(ch=='+'){
                if(c==0){
                    total=((int)st.charAt(i-1)-'0')+((int)st.charAt(i+1)-'0');
                    c++;}
                total=total+((int)st.charAt(i-1)-'0');
            }
            if(ch=='-'){
                if(c==0){
                    total=((int)st.charAt(i-1)-'0')-((int)st.charAt(i+1)-'0');
                    c++;}
                total=total-((int)st.charAt(i-1)-'0');
            }
        }
        System.out.println(total);
sc.close();
    }
}