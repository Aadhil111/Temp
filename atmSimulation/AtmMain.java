package atmSimulation;

import java.util.Scanner;

public class AtmMain {
    public static void main(String[] args) {
        int atmPin = 1234;
        AtmInterfaces obj = new AtmImplementation();
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to ATM Simulation Bank");

        System.out.println("Insert your ATM card \n If you have inserted your card type 'Y'");
        String AtmCard = input.next();
        while(true) {
            if (AtmCard.equals("Y")) {
                break;
            }
            else {
                System.out.println("Incorrect Card");
                System.out.println("Insert your ATM card \n If you have inserted your card type 'Y'");
                AtmCard = input.next();
            }
        }
        while(true){
            System.out.println("1. View Balance \n2. Withdraw \n3. Deposit \n4. Exit");
            System.out.println("Enter your Choice");
            int userChoice = input.nextInt();
            switch (userChoice){
                case 1:
                    System.out.println("Enter your PIN");
                    int pin = input.nextInt();
                    if (pin != atmPin){
                        System.out.println("Incorrect Pin");
                        break;
                    }
                    obj.viewBalance();
                    System.out.println("Transaction Successful");
                    System.out.println("Thank you for using our ATM");
                    System.out.println("Please collect your card");
                    break;

                case 2:
                    System.out.println("Enter your PIN");
                    int pin1 = input.nextInt();
                    if (pin1 != atmPin){
                        System.out.println("Incorrect Pin");
                         break;
                    }
                    System.out.println("Enter the Amount to Withdraw");
                    obj.withdraw(input.nextDouble());

                    break;

                case 3:
                    System.out.println("Enter your PIN");
                    int pin2 = input.nextInt();
                    if (pin2 != atmPin){
                        System.out.println("Incorrect Pin");
                        break;
                    }
                    System.out.println("Enter the Amount to Deposit");
                    System.out.println("Enter the Amount in Multiples of 100");
                    obj.dwposit(input.nextDouble());
                    break;

                case 4:
                    System.out.println("Thank you for using our ATM");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }

    }
}
