package encapsulation;

public class BankAccountDriver {

    public static void main(String[] args) {

        // Creating BankAccount Objects
        BankAccount A1 = new BankAccount(123456789L, "SBI", 50000, 1234);
        BankAccount A2 = new BankAccount(783473737L, "Canara", 75000, 6798);
        BankAccount A3 = new BankAccount(848484894L, "Baroda", 90000, 3968);

        // Display Details Method
        DisplayMethod(A1);
        DisplayMethod(A2);
        DisplayMethod(A3);
        
        // Displaying Balance by giving pin
        
        A1.CheckBalance(1234);
        A2.CheckBalance(6798);
        A3.CheckBalance(3968);
        
        A2.Deposit(5000);
        A3.WithDrawl(5000, 3968);
    }

    // Display Method
    public static void DisplayMethod(BankAccount A) {

        System.out.println("================ Bank Account Details ================");
        System.out.println("Account Number: " + A.getAccountNo());
        System.out.println("Bank Name: " + A.getBankName());
        System.out.println();
    }
}