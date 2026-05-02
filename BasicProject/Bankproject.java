package BasicProject;
import java.util.Scanner;

interface Transaction{
    void deposit(double amount);
    void withdraw(double amount);
}

abstract  class Account implements Transaction{
    private double balance;

    int accountNumber;

    Account(int accountNumber,double balance) {
        this .accountNumber=accountNumber;
        this. balance=balance;
    }

    public double getBalance(){
        return  balance;
    }

    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Deposite: "+amount);
        }
        else{
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance-=amount;
            System.out.println("Withdraw: "+amount);
        }

        else{
            System.out.println("Insufficient Balance");
        }
    }

    abstract  void calculateInterest();
}

class SavingsAccount extends Account{

    SavingsAccount(int accNO,double balance) {
        super(accNO, balance);
    }

    @Override

    void calculateInterest(){
        double interest=getBalance()*0.05;

        System.out.println("Saving Interest: "+interest);
    }
}

class CurrentAccount extends Account{

     CurrentAccount(int accNo,double  balance) {
        super(accNo, balance);
    }

    @Override
    void  calculateInterest(){
        System.out.println("No interest for Current Account");
    }
     
    
}

    
public class Bankproject{
   public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);

     System.out.print("Enter Account Number: ");
    int accNo = sc.nextInt();

    System.out.print("Enter Initial Balance: ");
    double balance = sc.nextDouble();

    System.out.println("Choose Account Type: 1. Savings  2. Current");
    int choice = sc.nextInt();

    Account acc;

    if (choice == 1) {
            acc = new SavingsAccount(accNo, balance);
        } else {
            acc = new CurrentAccount(accNo, balance);
        }

        int option;

        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Calculate Interest");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            option = sc.nextInt();

            switch (option) {
                case 1 -> {
                    System.out.print("Enter amount: ");
                    acc.deposit(sc.nextDouble());
             }

                case 2 -> {
                    System.out.print("Enter amount: ");
                    acc.withdraw(sc.nextDouble());
             }

                case 3 -> System.out.println("Balance: " + acc.getBalance());

                case 4 -> acc.calculateInterest();

                case 0 -> System.out.println("Thank you!");

                default -> System.out.println("Invalid choice");
            }

        } while (option != 0);

        sc.close();


   }
}




// Bank System Mini Project – OOP Explanation

// “I designed a simple Bank System to demonstrate all core OOP principles: encapsulation, abstraction, inheritance, polymorphism, and interfaces.

// First, for encapsulation, I kept sensitive data like account balance private. It can only be accessed or modified through controlled methods like deposit and withdraw. This ensures data safety and validation.

// Next, I used abstraction by creating an abstract Account class. It defines common properties such as balance and common behaviors like deposit and withdraw, but leaves interest calculation undefined. This hides implementation details and forces specific account types to define their own logic.

// Then, I applied inheritance by creating SavingsAccount and CurrentAccount classes that extend the Account class. This helps reuse common functionality while allowing specialization.

// For polymorphism, I implemented method overriding for interest calculation. Savings accounts calculate interest, while current accounts may not. The same method behaves differently depending on the object type, which is runtime polymorphism.

// Finally, I used an interface called Transaction that defines standard operations like deposit and withdraw. This ensures consistency and allows flexibility if we want to extend the system with other transaction types in the future.

// Overall, this design is modular, scalable, and closely resembles real-world banking systems. It also follows good OOP practices like separation of concerns and code reusability.”