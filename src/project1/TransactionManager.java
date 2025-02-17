package project1;
import java.util.Scanner;

/**
 *
 * @author Christian Espinal, Joelany Morales
 */
public class TransactionManager {
    
    Scanner input = new Scanner (System.in);
    AccountDatabase database = new AccountDatabase();

    public static void main(String[] args) { }

    /**
     *
     */
    public void run() {
        System.out.println("TransactionManager is running.");
        while (true) {
            String commandLine = input.nextLine().trim();
            if (commandLine.isEmpty())
                continue;
            String[] tokens = commandLine.split("\\s+");
            String command = tokens[0];
            if (command.equals("Q")) {
                System.out.println("Transaction Manager is terminated.");
                break;
            }
            processCommand(command, tokens);
        }
    }

    /**
     *
     */
    public void processCommand(String command, String [] tokens){
        switch (command){
            case "O": // open account
                openCommandHelper(tokens);
                break;
            case "C": // close account
                remove(tokens);
                break;
            case "D": // deposit
                deposit(tokens);
                break;
            case "W": // withdraw
                withdraw(tokens);
                break;
            case "P": //display accounts in the database with the order they are stored.
                System.out.println(database.printDatabaseInOrderStored());
                break;
            case "PA": // print archive
                database.printArchive();
                break;
            case "PB"://ordered by the branch locations first by county and then by the city name
                database.printByBranch();
                break;
            case "PH"://ordered by last name, first name, date of birth, and then by the account number.
               database.printByHolder();
                break;
            case "PT"://ordered by account type, then by account number
                database.printByType();
                break;
            case "Q": // quit
                break;
            default:
                System.out.println("Invalid Command!");
                break;
        }
    }

    /**
     *
     */
    public void openCommandHelper(String [] tokens) {
        Account acc = new Account();
        String s = acc.openAccount(tokens, database);
        String[] words = s.split(" ");
        if (words[words.length - 1].equals("opened")) {
            database.add(acc);
            System.out.println(s);
        } else {
            System.out.println(s);
        }
    }

    /**
     *
     */
    public String checkBranch(String branchCode) {
        switch (branchCode) {
            case "100":
                return "EDISON";
            case "200":
                return "BRIDGEWATER";
            case "300":
                return "PRINCETON";
            case "400":
                return "PISCATAWAY";
            case "500":
                return "WARREN";
            default:
                return "invalid";   
        }
    }

    /**
     *
     */
    public void withdraw(String[] tokens) {
        double amount = Double.parseDouble(tokens[2]);
        Account[] arr = database.getAccounts();
        
        // W 200021755 100
        String stringNumber = tokens[1];
        String fourDigitNumber = stringNumber.substring(stringNumber.length() - 4, stringNumber.length());         

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i].getAccountNumber().get4Number().equals(fourDigitNumber)) {
                AccountNumber accNumber = arr[i].getAccountNumber();
                database.withdraw(accNumber, amount);
                return;
            }
        }

        System.out.print("Withdraw Unsuccesful. project1.Account not found.");
    }

    /**
     *
     */
    public void deposit(String[] tokens) {
        double amount = Double.parseDouble(tokens[2]);
        Account[] arr = database.getAccounts();
        
        // W 200021755 100
        String stringNumber = tokens[1];
        String fourDigitNumber = stringNumber.substring(stringNumber.length() - 4, stringNumber.length());         

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i].getAccountNumber().get4Number().equals(fourDigitNumber)) {
                AccountNumber accNumber = arr[i].getAccountNumber();
                database.deposit(accNumber, amount);
                return;
            }
        }

        System.out.print("Deposit Unsuccesful. project1.Account not found.");
    }

    /**
     *
     */
    public void remove(String[] tokens) { 

        boolean commandIsNumber = Character.isDigit(tokens[1].charAt(0));
        Account[] arr = database.getAccounts();
        int size = database.getSize();

        if (commandIsNumber) { // C 12345789

            String stringNumber = tokens[1];
            String fourDigitNumber = stringNumber.substring(stringNumber.length() - 4, stringNumber.length());         

            for (int i = 0; i < size; i++) {
                if (arr[i].getAccountNumber().get4Number().equals(fourDigitNumber)) {
                    Account account = arr[i];
                    database.remove(account);
                    return;
                }
            }

            System.out.println("project1.Account does not exist. Can not be closed.");

        } else { // C Kate Lindsey 8/31/2001
            Date date = new Date(tokens[3]);
            for (int j = 0; j < 3; j++){
                for(int i = 0; i < size; i++){
                    if (arr[i].getHolder().getfname().equals(tokens[1]) && arr[i].getHolder().getlname().equals(tokens[2]) && arr[i].getHolder().getDate().equals(date)){
                        Account account = arr[i];
                        database.remove(account);
                        size--;
                    }
                }
            }
        }

    }

}//end class