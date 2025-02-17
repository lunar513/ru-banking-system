package project1;

/**
 * Represents a bank account database
 * @author Christian Espinal, Joelany Morales
 */
public class AccountDatabase {
    private Account[] accounts;
    private int size;
    private Archive archive;


    /**
     *
     */
    public AccountDatabase() {
        this.accounts = new Account[4];
        this.size = 0;
        this.archive = new Archive();
    }

    /**
     *
     */
    private int find(Account account){
        for (int i = 0; i < size; i++) {
            if (accounts[i].equals(account)) {
                return i;
            }
        }
        return Constants.NOT_FOUND; 
    }

    /**
     *
     */
    public int getSize(){
        return size;
    }

    /**
     *
     */
    public Account[] getAccounts(){
        return accounts;
    }

    /**
     *
     */
    private void grow(){
        int newSize = accounts.length * 2;  // Double the size
        Account[] newAccounts = new Account[newSize];  // Create a new array
        // Copy existing elements to the new array
        for (int i = 0; i < accounts.length; i++) {
            newAccounts[i] = accounts[i];
        }
        accounts = newAccounts;
    }

    /**
     *
     */
    public boolean contains(Account account){
        return find(account) != Constants.NOT_FOUND;
    }

    /**
     *
     */
    public boolean profileAndTypeExists (Profile profile, AccountType type){
        
        for (int i = 0; i < size; i++) {
            if (accounts[i].getHolder().equals(profile) && accounts[i].getType() == type) {
                return true;
            }
        }
        return false;
    }

    /**
     *
     */
    public void add(Account account){ // adds account to database 
        if (profileAndTypeExists(account.getHolder(), account.getType())) {
            System.out.println("project1.Account already exists in database.");
            return;
        }
        if (size == accounts.length) {
            grow(); // double the array size if full
        }
        accounts[size++] = account;
        // System.out.println(account.getType() + " account " + account.getAccountNumber() + " has been opened");
    }

    /**
     *
     */
    public boolean withdraw(AccountNumber number, double amount) {
        
        for (int i = 0; i < size; i++) {
                        
            if (accounts[i].getAccountNumber().equals(number)) {
                if (accounts[i].getBalance() >= amount) {
                    if (accounts[i].getType().equals(AccountType.MONEYMARKET)) {
                        double currentBalance = accounts[i].getBalance();
                        double possibleNewBalance = currentBalance - amount;
                        if (possibleNewBalance < 2000) {
                            accounts[i].setType(AccountType.SAVINGS);
                            accounts[i].getAccountNumber().setType(AccountType.SAVINGS);
                        }
                    }
                    accounts[i].withdraw(amount);
                    System.out.println("Withdrawal successful.");
                    return true;
                } else {
                    System.out.println("Unable to withdraw. Insufficient funds.");
                    return false;
                }
            }
        }
        
        System.out.println("Unable to withdraw. project1.Account not found.");
        return false;

    }

    /**
     *
     */
    public void deposit(AccountNumber number, double amount) {
        
        for (int i = 0; i < size; i++) {
            if (accounts[i].getAccountNumber().equals(number)) {
                accounts[i].deposit(amount);
                System.out.println("Deposit successful.");
            }
        }
    }

    /**
     *
     */
    public String printDatabaseInOrderStored() {
        if (size == 0) {
            return "project1.Account database is empty!";
        }
        
        String s = "\n*List of accounts in the account database. \n";
        for (int i = 0; i < size; i++) {
            s += accounts[i].toString();
            s += "\n";
        }
        s += "*end of list.\n";
        return s;

    }

    /**
     *
     */
    public void printArchive() {
        archive.print();
    }

    /**
     * displays the list of accounts in the database, ordered by the branch
     * locations first, by county and then by the city name
     */
    public void printByBranch() {

        if (size == 0) {
            System.out.println("Database is empty.");
            return;
        }

        for (int i = 0; i < size - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < size; j++) {
                Branch branch1 = accounts[j].getBranch();
                Branch branch2 = accounts[minIndex].getBranch();

                int countyComp = branch1.getCounty().compareTo(branch2.getCounty());
                int nameComp = branch1.name().compareTo(branch2.name());

                if (countyComp < 0 || (countyComp == 0 && nameComp < 0)) {
                    minIndex = j;
                }
            }

            Account temp = accounts[i];
            accounts[i] = accounts[minIndex];
            accounts[minIndex] = temp;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(accounts[i]);
        }
    }

    /**
     * display the list of accounts ordered by the account holder’s profile, last name, first name, date
     * of birth, and then by the account number.
     */
    public void printByHolder() {
        if (size == 0) {
            System.out.println("Database is empty.");
            return;
        }

        for (int i = 0; i < size - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < size; j++) {
                Profile prof1 = accounts[j].getHolder();
                Profile prof2 = accounts[minIndex].getHolder();

                int lnameComp = prof1.getlname().compareTo(prof2.getlname());
                int fnameComp = prof1.getfname().compareTo(prof2.getfname());
                int dateComp = prof1.getDate().compareTo(prof2.getDate());
                int accComp = accounts[j].getAccountNumber().compareTo(accounts[minIndex].getAccountNumber());

                if (lnameComp < 0 || (lnameComp == 0 && fnameComp < 0) ||
                        (lnameComp == 0 && fnameComp == 0 && dateComp < 0) ||
                        (lnameComp == 0 && fnameComp == 0 && dateComp == 0 && accComp < 0)) {
                    minIndex = j;
                }
            }
            Account temp = accounts[i];
            accounts[i] = accounts[minIndex];
            accounts[minIndex] = temp;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(accounts[i]);
        }
    }

    /**
     *
     */
    public void printByType() {//ordered by account type, then by account number
        System.out.println("Accounts Sorted by Type:");
        if (size == 0) {
            System.out.println("Database is empty.");
            return;
        }

        for (int i = 0; i < size - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < size; j++) {
                AccountType type1 = accounts[j].getType();
                AccountType type2 = accounts[minIndex].getType();

                int accTypeComp = type1.compareTo(type2);
                int accNumbComp = accounts[j].getAccountNumber().compareTo(accounts[minIndex].getAccountNumber());

                if (accTypeComp < 0 || (accTypeComp == 0 && accNumbComp < 0)) {
                    minIndex = j;
                }
            }

            Account temp = accounts[i];
            accounts[i] = accounts[minIndex];
            accounts[minIndex] = temp;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(accounts[i]);
        }
    }

    /**
     *
     */
    public void remove(Account account){ //replace it with the last item, close account and move it to archive 
        archive.add(account);
        int index = find(account);
        if (index == Constants.NOT_FOUND) {
            System.out.println("Remove unsuccessful. project1.Account does not exists.");
            return;
        }
        accounts[index] = accounts[size - 1];
        accounts[size - 1] = null;
        size --;
        System.out.println("Remove successful. project1.Account is in the archive.");
    }

}//end class
