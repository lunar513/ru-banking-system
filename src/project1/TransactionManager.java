package project1;
import java.util.Scanner;

/**
 * Manages transactions for a banking system, allowing users to open, close,
 * deposit, withdraw, and display accounts using command-line input.
 * Handles various operations on an AccountDatabase.
 * @author Christian Espinal, Joelany Morales
 */
public class TransactionManager {
    
    Scanner input = new Scanner (System.in);
    AccountDatabase database = new AccountDatabase();

    /**
     * entry point of the program.
     * @param args
     */
    public static void main(String[] args) { }

    /**
     * Runs the transaction manager, continuously processing user commands.
     * until the user enters 'Q' to quit.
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
     * Processes a given command based on user input and executes the corresponding operation.
     * @param command The command entered by the user.
     * @param tokens user input.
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
     * Helper method to open an account based on user input.
     * @param tokens user input.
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
     * Checks if a given branch code corresponds to a valid branch location.
     * @param branchCode The branch code as a string.
     * @return The branch location name or "invalid".
     */
    public String checkBranch(String branchCode) {
        switch (branchCode){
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
     * Processes a withdrawal transaction for an account.
     * @param tokens user input.
     */
    public void withdraw(String[] tokens) {
        Account[] arr = database.getAccounts();
        String stringAmount = tokens[2];
        String stringNumber = tokens[1];
        String fourDigitNumber = stringNumber.substring(stringNumber.length() - 4, stringNumber.length());
        boolean exists = false;
        for(int i = 0; i < database.getSize() - 1; i++){
            if (arr[i].getAccountNumber().toString().equals(stringNumber)){
                exists = true;
            }
        }
        if (exists == false){
            System.out.println(stringNumber + " does not exist");
            return;
        }
        try{
            double amount = Double.parseDouble(stringAmount);
        } catch (NumberFormatException e) {
            System.out.println("For input string: \"" + stringAmount + "\" - not a valid amount.");
            return;
        }
        double withdrawAmount = Double.parseDouble(stringAmount);
        if (withdrawAmount <= 0 ){
            System.out.println(withdrawAmount + " withdrawal amount cannot be 0 or negative.");
            return;
        }
        for (int i = 0; i < database.getSize() - 1; i++) {
            if (arr[i].getAccountNumber().get4Number().equals(fourDigitNumber)) {
                AccountNumber accNumber = arr[i].getAccountNumber();
                if (arr[i].getBalance() >= withdrawAmount) {
                    if (arr[i].getType().equals(AccountType.MONEYMARKET)) {
                        double currentBalance = arr[i].getBalance();
                        double possibleNewBalance = currentBalance - withdrawAmount;
                        if (possibleNewBalance < 2000) {
                            System.out.print(stringNumber + " is downgraded to SAVINGS - ");
                            arr[i].setType(AccountType.SAVINGS);
                            arr[i].getAccountNumber().setType(AccountType.SAVINGS);
                        }
                    }
                } else {
                    System.out.println(stringNumber + " - insufficient funds.");
                    return;
                }
                database.withdraw(accNumber, withdrawAmount);
                System.out.println("$" + withdrawAmount + " withdrawn from " + stringNumber);
                return;
            }
        }
    }

    /**
     * Processes a deposit transaction for an account
     * @param tokens user input.
     */
    public void deposit(String[] tokens) {

        Account[] arr = database.getAccounts();
        String stringAmount = tokens[2];

        try{
            double amount = Double.parseDouble(stringAmount);
        } catch (NumberFormatException e) {
            System.out.println("For input string: \"" + stringAmount + "\" - not a valid amount.");
            return;
        }

        double deposit = Double.parseDouble(stringAmount);
        if (deposit <= 0 ){
            System.out.println(deposit + " - deposit amount cannot be 0 or negative.");
            return;
        }
        String stringNumber = tokens[1];
        String fourDigitNumber = stringNumber.substring(stringNumber.length() - 4, stringNumber.length());         

        for (int i = 0; i < database.getSize() - 1; i++) {
            if (arr[i].getAccountNumber().get4Number().equals(fourDigitNumber)) {
                AccountNumber accNumber = arr[i].getAccountNumber();
                database.deposit(accNumber, deposit);
                System.out.println("$" + deposit + " deposited to " + stringNumber);
                return;
            }
        }

        System.out.println(stringNumber + " does not exist");
    }

    /**
     * Closes an account or all accounts associated with a user
     * @param tokens user input.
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
                    System.out.println(stringNumber + " is closed and moved to archive; balance set to 0.");
                    return;
                }
            }
            System.out.println(stringNumber + " account does not exist.");
        } else { // C Kate Lindsey 8/31/2001
            String temp = tokens[1] + " " + tokens[2];
            boolean deleted = false;
            String name = "";
            Date date = new Date(tokens[3]);
            for (int j = 0; j < 3; j++){
                for (int i = 0; i < size - 1; i++){
                    if (arr[i].getHolder().getfname().equalsIgnoreCase(tokens[1]) && arr[i].getHolder().getlname().equalsIgnoreCase(tokens[2])
                            && arr[i].getHolder().getDate().equals(date)){
                        Account account = arr[i];
                        name = arr[i].getHolder().toString();
                        database.remove(account);
                        size--;
                        deleted = true;
                    }
                }
            }
            if (deleted == true){
                System.out.println("All accounts for " + name + " are closed and moved to archive; balance set to 0.");
            }else{
                System.out.println(temp + " does not have any accounts in the database.");
            }
        }
    }
}//end class