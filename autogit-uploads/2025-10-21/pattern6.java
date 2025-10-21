class pattern6 {
    public static void main(String args[]){
    int i,j,c,t=0;
    for(i=1;i<=5;i++){
        c=i+t;
        for(j=1;j<=5;j++){
            
            System.out.print(c+" ");
            c=c+2;
        }
        t++;
        System.out.println();
    }
    }
}
