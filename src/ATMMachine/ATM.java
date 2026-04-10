package ATMMachine;

import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class ATM {

    public double CurrentBalanced;
    public ATM(double balanced){
        this.CurrentBalanced = balanced;
    }

//    1. Check Balanced
    public void CheckBalanced(){
        System.out.println("Your Current Balanced : "+CurrentBalanced);
    }

//    2. Deposit Amount to SBI BANK
    public void Deposit(double depositAmount){
        if (depositAmount > 0){
            CurrentBalanced += depositAmount; // CurrentBalanced = CurrentBalanced + depositAmount;
            System.out.println("You have deposit "+depositAmount+"rs");
            CheckBalanced();
        }else{
            System.out.println("Deposit Not Receive.....!");
        }
    }

//    3. Withdraw Amounts your SBI ATM.
    public void Withdraw(double withdrawAmount){
        if (withdrawAmount > 0 && withdrawAmount <= CurrentBalanced){
            CurrentBalanced -= withdrawAmount;
            System.out.println("You have withdraw "+withdrawAmount+"rs");
            CheckBalanced();
        }else{
            System.out.println("Insufficient Balance in your Bank Account.");
        }
    }



    public static void main(String[] args) {

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();

//        1. Time Stamp from Local Machine
        System.out.println("---------------------| DATE |--------| TIME |--------------------------------");
        System.out.println("\t\t\t\t\t"+date+" \t "+time);

//        2. Some Designed
        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println("**************| Welcome to SBI ATM |*****************");
        System.out.println("--------------------------------------------------------------------------");

//        3. Give Some Message before reading your card details.
        System.out.println("Welcome! Please insert your card do not remove your card yet...");

//        4. Create a Thread sleep method for waiting the thread.
        try{
            Thread.sleep(3000);
        }catch (InterruptedException interruptedException){
            throw new RuntimeException(interruptedException);
        }
        Toolkit.getDefaultToolkit().beep();

        Scanner scanner = new Scanner(System.in);
        ATM atm = new ATM(5000);

//        5. Store the pin in the database like a temporary variable;
        int Atm_Pin = 5247;

        System.out.println("Enter your pin : ");
        int EnterPin = scanner.nextInt();

//        6. Check your pint correct or not.
        if (EnterPin != Atm_Pin){
            System.out.println("Incorrect Pin Please Try Again..");
            System.exit(0);
        }else{
            System.out.println();
            System.out.println("Welcome to SBI Bank ATM ");
        }

//        7. While for the usable iteration
        while (true) {

            System.out.println();
            System.out.println("1. Check Balance ");
            System.out.println("2. Deposit ");
            System.out.println("3. Withdraw ");
            System.out.println("4. Cancel Transaction");

            System.out.println();
            System.out.println("Select an option");
            int option = scanner.nextInt();

            switch (option) {

                case 1:
                    atm.CheckBalanced();
                    break;

                case 2:
                    System.out.println("Enter deposit amount : ");
                    double depositAmount = scanner.nextDouble();
                    atm.Deposit(depositAmount);
                    break;

                case 3:
                    System.out.println("Enter withdraw amount : ");
                    double withdrawAmount = scanner.nextDouble();
                    atm.Withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thanks for using SBI BANK ATM\nHave a good day");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option please try again..!");
                    break;
            }
        }
    }
}
