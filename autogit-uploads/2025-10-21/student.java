class student {
    String roll;
    String name;
    static String clg="URCET";

    void display(){
        System.out.println(roll+" "+name+" "+clg);
    }
}
class main1{
    public static void main(String args[]){
student s1=new student();
student s2=new student();
s1.roll="21NG1A0579";
s1.name="Pushkar";
student.clg="JNTUK";
// System.out.println(s1.clg);
s1.display();
s2.roll="21NG1A05C3";
s2.name="Vema";
s2.display();
s2.roll="22NG1A05C4";
s2.name="Rajashekhar Sunkara";                              
s2.display();

    }
}
