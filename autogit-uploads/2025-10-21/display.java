class display {
    String name;
    String roll;

    static void show(display obj){
        System.out.println(obj.name+" "+obj.roll);
    }
}
class main23{
    public static void main(String args[]){
        display d1=new display();
        d1.name="pushkar";
        d1.roll="21NG1A0579";
        display.show(d1);
    }
}
