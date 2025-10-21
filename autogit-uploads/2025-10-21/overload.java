class calc{
    int add(int a,int b){
        return a+b;
    }
    double add(double a, double b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
}
class overload{
    public static void main(String args[]){
calc c1=new calc();
System.out.println(c1.add(5,6));
System.out.println(c1.add(5.235,7.256));
System.out.println(c1.add(1,5,9));
System.out.println(c1.add(7,5));

    }
}