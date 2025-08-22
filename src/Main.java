import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);


        String name = "Gabriel Plinta";
        String accountType = "Current";
        double initialBalance = 3000;



        String initialMessage = """ 
        ***********************************
        Initial Client Data:
        Name:             %s
        Account Type:     %s
        Initial Balance:  €%.2f
        ***********************************
        """.formatted(name,accountType,initialBalance);

        System.out.println(initialMessage);


        String menu = """
        Operations:
        1 - Consult balance
        2 - Receive an amount
        3 - Send an amount
        4 - Show menu
        5 - Exit
        """;

        
        System.out.println(menu);
        System.out.println("Please select an option");

        double balance = initialBalance;
        int choice = read.nextInt();

        while (choice != 5) {
            switch (choice) {
                case 1:
                    System.out.println("Your balance is €" + balance);
                    break;
                case 2:
                    System.out.println("Please provide the amount to receive: ");
                    double amountReceive = read.nextDouble();
                    balance += amountReceive;
                    System.out.println("Your new balance is €" + balance);
                    break;
                case 3:
                    System.out.println("Please provide the amount that you will pay: ");
                    double amountPay = read.nextDouble();
                    if (amountPay == balance) {
                        System.out.println("Careful! The amount to pay is the same as your balance! Press 'y' to confirm or 'n' to stop!");
                        char confirmation = read.next().charAt(0);
                        if (confirmation == 'y') {
                            balance -= amountPay;
                            System.out.println("You new balance is €" + balance);
                        } else {
                            System.out.println("Transaction not executed");
                        }
                    } else if (amountPay > balance) {
                        System.out.println("Insufficient Balance! Add more money to the account.");
                    } else {
                        balance -= amountPay;
                        System.out.println("You new balance is €" + balance);
                    }
                    break;
                case 4:
                    System.out.println(menu);
                    break;
                default:
                    System.out.println("Invalid Option");

            }

            System.out.println("Please select an option:");
            choice = read.nextInt();

        }

        System.out.println("Application exited!");
    }
}
