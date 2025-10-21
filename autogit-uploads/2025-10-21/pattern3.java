class pattern3{
    public static void main(String args[]){
        for(int i = 0;i < 5;i++){
            int c = i;
            if(c < 5){
                for(int j = 0;j < (5 - c);j++){
                    System.out.print(" ");
                }
                for(int j = 0;j < c;j++){
                    System.out.print("* ");
                }
            }
            else{
                c = 5 - c;
                for(int j = 0;j < (5 - c);j++){
                    System.out.print(" ");
                }
                for(int j = 0;j < c;j++){
                    System.out.print("* ");
                }
            }
            System.out.println();
     }
    }
}