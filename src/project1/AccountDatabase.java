package project1;

/**
 * Represents a bank account database
 *
 */
public class AccountDatabase {
    private Account[] accounts;
    private int size;
    private Archive archive;

    /**
     * Builds an AccountDatabase size 4
     */
    public AccountDatabase() {
        this.accounts = new Account[4];
        this.size = 0;
        this.archive = new Archive();
    }

    /**
     * Finds the index of the given account in the database
     * @param account The account to find
     * @return The index of the account if found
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
     * Gets the number of accounts currently in the database
     *
     * @return Size of the database
     */
    public int getSize(){
        return size;
    }

    /**
     * Retrieves the list of accounts in the database
     *
     * @return Array of accounts
     */
    public Account[] getAccounts(){
        return accounts;
    }

    /**
     * Doubles the capacity of the account array when full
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
     *Checks if the database contains a given account
     *
     * @param account The account to check
     * @return True if the account exists
     *
     */
    public boolean contains(Account account){
        return find(account) != Constants.NOT_FOUND;
    }

    /**
     * Checks if an account with the specified profile and account type exists.
     *
     * @param profile The profile to search for
     * @param type The account type to search for
     * @return True if an account with the given profile and type exists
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
     * Adds an account to the database
     *
     * @param account The account to be added
     *
     */
    public void add(Account account){ // adds account to database
        if (size == accounts.length) {
            grow(); // double the array size if full
        }
        accounts[size++] = account;
    }

    /**
     * Withdraws a specified amount from an account with the given account number
     *
     * @param number The account number
     * @param amount The amount to withdraw
     * @return True if the withdrawal is successful
     */
    public boolean withdraw(AccountNumber number, double amount) {
        
        for (int i = 0; i < size; i++) {

            if (accounts[i].getAccountNumber().equals(number)) {
                accounts[i].withdraw(amount);
                return true;
            }
        }
        return false;
    }

    /**
     * Deposits a specified amount into an account with the given account number
     *
     * @param number The account number
     * @param amount The amount to deposit
     *
     */
    public void deposit(AccountNumber number, double amount) {
        
        for (int i = 0; i < size; i++) {
            if (accounts[i].getAccountNumber().equals(number)) {
                accounts[i].deposit(amount);
            }
        }
    }

    /**
     *
     * Prints the accounts in the order they were stored
     *
     * @return A string of all accounts in order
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
//        if (index == Constants.NOT_FOUND) {
//            System.out.println("Remove unsuccessful. Account does not exists.");
//            return;
//        }
        accounts[index] = accounts[size - 1];
        accounts[size - 1] = null;
        size --;
//        System.out.println("Remove successful. Account is in the archive. Balance set to 0.");
    }

}//end class
