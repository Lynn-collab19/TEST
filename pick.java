 import java.util.Scanner;

 public class pick {
    public static void main(String[] args) {
        Scanner picks = new Scanner(System.in);
        int balance = 0;   
        
        int choice=1;
        while (choice == 1) {
            System.out.println("****WELCOME TO MTN****");
            System.out.println("select option");
            System.out.println("1. check balance");
            System.out.println("2.Deposit");
            System.out.println("3. Withdrawl");
            int user_choice = picks.nextInt();
            switch (user_choice) {
            case 1:
            System.out.println("Your current balance is "+balance); 
               break;
            case 2:
            System.out.println("Enter amount you would like to deposit");
            int deposit = picks.nextInt();
            balance += deposit;
            System.out.println("**Receipt**");
            System.out.println("Deposited: "+ deposit);
            System.out.println("Fee: 0");
            System.out.println("Balance: " + balance);
            System.out.println("Thank you");
            break;

            case 3:
            double feeonbalance = balance * 0.015;
            double withdrawlable_amount = balance - feeonbalance;
            System.out.println("Enter amount you want to withdrawl");
            int withdrawl = picks.nextInt();

            if (withdrawl < 0) {
               System.out.println("Inalid input, please try again");            
            }
            else if (withdrawl > withdrawlable_amount) {
               System.out.println("insufficient balance, you maximum withdraw can be" + withdrawlable_amount);            
            }
            else if (withdrawl < withdrawlable_amount) {
               double fee = withdrawl * 0.015;
               balance -= (fee + withdrawl);
               System.out.println("**Receipt**");
            System.out.println("Withdrew: "+ withdrawl);
            System.out.println("Fee: " + fee);
            System.out.println("Balance: " + balance);
            System.out.println("Thank you");
            }
            else{
               System.out.println("invalid input, try again");
            }
         
            default:
            System.out.println("invalid input, try again");
               break;
         }
         choice = 1;

        }

      
        
    }
 
    
 } 
    

