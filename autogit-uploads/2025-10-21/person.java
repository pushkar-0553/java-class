class person {
    String name;
    int age;
    String addr;
    person(){
        name="Pushkar";
        age=21;
        addr="Guntur";
    }

    void displayDetails(){
        System.out.println(name+" "+age+" "+addr);
    }
}
class Main1{
    public static void main(String args[]){
        person p1=new person();
        p1.displayDetails();
    } 
}
