class pattern9 {
    public static void main(String args[]){
    int i,j,c=5,t=c;
    for(i=1;i<=5;i++){
    t=c;
        for(j=1;j<=5;j++){
            System.out.print(t+" ");
           t=t+5;
        }
        c=c-1;
        System.out.println();
    }
    }
}
