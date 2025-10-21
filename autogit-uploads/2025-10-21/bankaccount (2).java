import java.util.*;

class Details {
    int accno[] = new int[9];
    String name[] = new String[9];
    String type[] = new String[9];
    double balance[] = new double[9];
    String date[] = new String[9];
    int password[] = new int[9];
    static int i = 1;
}

class account extends Details {
    void get() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Name:");
        name[i] = sc.nextLine();
        System.out.println("Enter minimum balabnce:");
        balance[i] = sc.nextDouble();
        if (balance[i] <= 25000) {
            type[i] = "savings";
        } else {
            type[i] = "current";
        }
        System.out.println("Enter date of open:");
        date[i] = sc.next();
        accno[i] = 1800580 + i;
        System.out.println("Enter password:");
        int pass = sc.nextInt();
        System.out.println("Confirm password:");
        int c = sc.nextInt();
        if (pass == c) {
            password[i] = pass;
        }

    }

    void show(int j) {
        System.out.println("Name of the customer:" + name[j]);
        System.out.println("Bank account number:" + accno[j]);
        System.out.println("Balance:" + balance[j]);
        System.out.println("Type of account:" + type[j]);
        System.out.println("account password:" + password[j]);
        System.out.println("Date of open:" + date[j]);
        System.out.println("*******************************");
        i = i + 1;
    }

    void deposit(int g) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter amount youwant to deposit:");
        int amt1 = in.nextInt();
        balance[g] = amt1 + balance[g];
    }
   

    void withdraw(int g) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter amount you need to withdraw:");
        int amt2 = in.nextInt();
        double b = balance[g];
        balance[g] = balance[g] - amt2;
        if (type[g] == "current" && balance[g] < b - 10000) {
            System.out.println("Amount can't be drawn");
            balance[g] = balance[g] + amt2;
        } else if (balance[g] < 500) {
            System.out.println("Amount can't be drawn");
            balance[g] = balance[g] + amt2;
        } else
            System.out.println("Entered format is invalid");

    }
void checkBalance(int g){
    System.out.println("Balance is - " + balance[g]);
}
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        account a = new account();
        do {
            System.out.println("**********************************************");
            System.out.println(
                    "1.Create new Account \n2.Enter into Existing Account \n3.Account details \n Enter ur option:");
            int c = sc.nextInt();
            switch (c) {
                case 1:
                    a.get();
                    a.show(i);
                    break;
                case 2:
                    System.out.println("Enter Account No:");
                    int acc = sc.nextInt();
                    int q = acc % 10;
                    System.out.println("Enter password:");
                    int p = sc.nextInt();
                    if (p == a.password[q]) {
                        System.out.println("1.Deposit \n 2.Withdraw \n 3.Bank Balance \n Enter ur option:");
                        int cho = sc.nextInt();
                        if (cho == 1) {
                            a.deposit(q);
                        } else if (cho == 2) {
                            a.withdraw(q);
                        } else if (cho == 3) {
                            a.checkBalance(q);
                        }
                    } else {
                        System.out.println("Wrong password");
                    }
                    break;
                case 3:
                    System.out.println("Enter account number:");
                    int acno = sc.nextInt();
                    int r = acno % 10;
                    System.out.println(r);
                    a.show(r);
                    break;

            }
            
    

            System.out.println("     *****Thank u for visiting*****     \n     *****Please visit again*****");
        } while (1 > 0);
    
}
}