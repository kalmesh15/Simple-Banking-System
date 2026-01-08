import java.util.Scanner;

public class Bank {
    static Scanner scanner=new Scanner(System.in);
    public static void main(String[] args) {
        //variable declaration
        double balance=10000;
        boolean isrunning=true;
        int choice;
        while (isrunning) {
            
        //Display Menu
        System.out.println("**************************");
        System.out.println("1.Balance");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");
        System.out.println("4.Exit");
        System.out.println("**************************");
        System.out.println("Enter your choice(1-4):");
        choice=scanner.nextInt();
        switch(choice){
            case 1 ->showBalance(balance);
            case 2 ->balance+=deposit();
            case 3 ->balance-=withdraw(balance);
            case 4 ->isrunning=false;
            default ->System.out.println("Invalid choice");
        }
        System.out.println("**************************");
        System.out.println("Thank you! Have a nice day!");
        System.out.println("**************************");
        }


    }
    static void showBalance(double balance){

        System.out.printf("$%.2f\n", balance);
        System.out.println("*************************");
    }
    static double deposit(){
        double amount;
        System.out.println("Enter the amount to be deposit:");
        amount=scanner.nextDouble();
        if(amount<0){
            System.out.println("Amount should be in positive!");
            return 0;
        }
        else{
            return amount;
        }
    }
    static double withdraw(double balance){
        double amount;
        System.out.println("Enter amount to  be withdrawn:");
        amount=scanner.nextDouble();
        if (amount>balance) {
            System.out.println("INSUFFICIENT FUND!");
            return 0;
        }
        else if (amount<0) {
            System.out.println("Amount should be positive:");
            return 0;
        }
        else{
            return amount;
        }
        
    }
}