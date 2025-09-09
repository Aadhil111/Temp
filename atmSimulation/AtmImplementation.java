package atmSimulation;
import java.util.Scanner;

public class AtmImplementation implements AtmInterfaces{
    AtmSimulation atm = new AtmSimulation();

    public void viewBalance() {
        System.out.println("Your Account Balance....");
        System.out.println("Your Current Balance is : " + atm.getBalance());
    }

   public void withdraw(double withdrawalAmount) {
        Scanner input = new Scanner(System.in);

        if (withdrawalAmount%100 ==0){
            if (withdrawalAmount<=atm.getBalance()){
                System.out.println("Confirm ?Y/N");
                String userConfirm = input.next();
                if (userConfirm.equals("Y")){
                    System.out.println("collect your cash " +withdrawalAmount);
                    atm.setBalance(atm.getBalance()-withdrawalAmount);
                    viewBalance();
                    System.out.println("Transaction Successful");
                    System.out.println("Thank you for using our ATM");
                    System.out.println("Please collect your card");
                }

            }
            else{
                System.out.println("Transaction Failed due to insufficient Balance");
            }
        }
        else {
            System.out.println("Transaction Failed");
        }
    }

    public void dwposit(double depositAmount) {
        Scanner input = new Scanner(System.in);
        System.out.println("Confirm ?Y/N");
        String userConfirm = input.next();
        if(userConfirm.equals("Y")){
            System.out.println(depositAmount + " Deposited Succesfully");
            atm.setBalance(atm.getBalance()+depositAmount);
            viewBalance();
            System.out.println("Transaction Successful");
            System.out.println("Thank you for using our ATM");
            System.out.println("Please collect your card");
        }
        else {
            System.out.println("Transaction Failed");
        }
    }

}
