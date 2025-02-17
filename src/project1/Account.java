package project1;

/**
 * Represents a bank account with an account number, account holder, balance, branch, and account type.
 * @author Christian Espinal, Joelany Morales
 */
public class Account implements Comparable<Account> {
    private AccountNumber number;
    private Profile holder;
    private double balance;
    private Branch branch;
    private AccountType type;

    /**
     * Default constructor for project1.Account object.
     */
    public Account () {}

    /** 
     * Constructs ann Account with a type, branch, holder, and balance.
     * Initializes the account number based on the branch and type.
     * @param type The type of account.
     * @param branch The branch where the account is held.
     * @param holder The profile of the account holder.
     * @param balance The initial balance of the account.
     */
    public Account(AccountType type, Branch branch, Profile holder, double balance) {
        this.type = type;
        this.branch = branch;
        this.holder = holder;
        this.balance = balance;
        this.number = new AccountNumber(branch, type); 
    }

    /**
     * Constructs an Account with a branch
     * @param branch The branch where the account is held.
     */
    public Account(Branch branch) { this.branch = branch; }

    /**
     * Gets the branch of this account.
     * @return The account branch.
     */
    public Branch getBranch() { return this.branch; }

    /**
     * Gets the account number of this account.
     * @return The account number.
     */
    public AccountNumber getAccountNumber() {
        return this.number;
    }

    /**
     * Gets the current balance of the account.
     * @return The account balance.
     */
    public double getBalance() {
        return this.balance;
    }

    /**
     * Gets the profile of the account holder.
     * @return The account holder's profile.
     */
    public Profile getHolder(){
        return this.holder;
    }

    /**
     * Gets the type of the account.
     * @return The account type.
     */
    public AccountType getType(){
        return this.type;
    }

    /**
     * Sets the type of the account.
     * @param type The new account type.
     */
    public void setType(AccountType type){
        this.type = type;
    }

    /**
     * Compares this account to another account based on their account numbers.
     * @param other The other account that it is being compared to.
     * @return A negative integer, zero, or a positive integer to indicate if the account is less than, equal to, or greater than the other.
     */
    @Override
    public int compareTo (Account other){
        return this.number.compareTo(other.number);
    }   

    /**
     * Returns a string representation of the account.
     * @return A string containing account details.
     */
    @Override
    public String toString() {
        return "project1.Account#[" + number + "] Holder["+ holder +  "] Balance[$" + balance + "] project1.Branch["+ branch.name() + "]";
    }

    /**
     * Checks if this account is equal to another if they have the same account number.
     * @param obj The object/account to compare with this account.
     * @return true if the accounts are equal, else false.
     */
    @Override
    public boolean equals (Object obj){
      if (obj instanceof Account) {
        Account acc = (Account) obj;
        return acc.number.equals(this.number);
      }
      return false;
    }

    /**
     * Sets all of the details of an account, including type, branch, holder, and initial deposit.
     * @param commandArr An array of strings containing account details.
     */
    public String openAccount(String[] commandArr, AccountDatabase database) {
    
        String accountType = commandArr[1].toUpperCase();
        if (!accountType.equals("CHECKING") && !accountType.equals("SAVINGS") && !accountType.equals("MONEYMARKET")) {
            return commandArr[1] + " - invalid account type.";
        }
        AccountType temp = AccountType.valueOf(accountType);

        this.type = temp;
        String cityName = commandArr[2].toUpperCase();
        if (!cityName.equals("EDISON") && !cityName.equals("BRIDGEWATER") && 
            !cityName.equals("PRINCETON") && !cityName.equals("PISCATAWAY") && 
            !cityName.equals("WARREN")) {
            return cityName + " - invalid branch.";
        }
        Branch branch = Branch.valueOf(cityName);
        this.branch = branch;
    
        String fname = commandArr[3];
        String lname = commandArr[4];
        String dateStr = commandArr[5];
    
        Date dob = new Date(dateStr);
        if (!dob.isValid()) {
            return "DOB invalid: " + dateStr + " not a valid calendar date!";
        }

        if (dob.isTodayOrFuture()) {
            return "DOB invalid: " + dateStr + " cannot be today or a future day";
        }

        if (dob.isUnder18()) {
            return "Not eligible to open: " + dateStr + " under 18";
        }
    
        Profile holder = new Profile(fname, lname, dob);
        this.holder = holder;

        String tempDeposit = commandArr[6];
        try{
            double deposit = Double.parseDouble(tempDeposit);
        } catch (NumberFormatException e) {
            return "For input string: " + tempDeposit + " - not a valid amount.";
        }

        // check if profile exists
        if (database.profileAndTypeExists(holder, type) == true) {
            // John Doe already has a checking account.
            return fname + " " + lname + " already has a " + type + " account.";
        }

//        String tempDeposit = commandArr[6];
        if (!checkDeposit(tempDeposit, type).equals("valid deposit")) {
            return checkDeposit(tempDeposit, type);

        }

        double deposit = Double.parseDouble(tempDeposit);
        this.balance = deposit;
        this.number = new AccountNumber(branch, temp);
        String s = this.type.name() + " account " + this.getAccountNumber().toString() + " has been opened";
        return s;
    }
    

    /**
     * Withdraws an amount from the account.
     * @param amount The amount of money wanted to withdraw.
     */
    public void withdraw (double amount){
        this.balance -= amount;
    }

    /**
     * Deposits an amount into the account.
     * @param amount The amount of money wanted to deposit.
     */
    public void deposit (double amount){
        if (amount > 0){
            this.balance += amount; 
        }
    }

    /**
     * Checks if the deposit amount is valid
     * @param tempDeposit
     */
    public String checkDeposit(String tempDeposit, AccountType type){
        try{
            double deposit = Double.parseDouble(tempDeposit);
        } catch (NumberFormatException e) {
            return "For input string: " + tempDeposit + " - not a valid amount.";
        }
        double deposit = Double.parseDouble(tempDeposit);
        if (deposit <= 0 ){
            return "Initial deposit cannot be 0 or negative.";
        }
        if (type.equals(AccountType.MONEYMARKET) && deposit < 2000){
            return "Minimum of $2,000 to open a Money Market account.";
        }
        //abc
        //other
        return "valid deposit";
    }

}//end class
