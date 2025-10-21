class pattern8 {
    public static void main(String args[]){
    int i,j,c=5,t=c,t1=1,t2=9;
    for(i=1;i<=5;i++){
    t=c;
        for(j=1;j<=5;j++){
            System.out.print(t+" ");
            if(j%2==0){t=t+t2;}
            else{t=t+t1;}
        }
        c=c-1;
        t1=t1+2;t2=t2-2;

    
        System.out.println();
    }
    }
}
