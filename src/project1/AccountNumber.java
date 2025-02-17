package project1;
import java.util.Random;

/**
 * Represents an account number associated with a bank account.
 * Each account number consists of a branch code, an account type code,
 * and a randomly generated four-digit serial number.
 * @author Christian Espinal, Joelany Morales
 */
public class AccountNumber implements Comparable <AccountNumber>{
    public static final int SEED = 9999;
    public static final int SEEDLENGTH = 4;
    private static final Random RANDOM = new Random();

    private Branch branch;
    private AccountType type;
    private String number;

    /**
     * Constructs an AccountNumber with the given branch and account type.
     * Generates a unique 4-digit account number.
     *
     * @param branch The branch associated with the account.
     * @param type The type of the account.
     */
    public AccountNumber(Branch branch, AccountType type) {
        this.branch = branch;
        this.type = type;
        this.number = generateNumber();
    }

    /**
     * Generates a random 4-digit account number using a fixed seed range.
     * Makse sure the number is always a 4-digit string with leading zeros if necessary.
     *
     * @return A 4-digit string representing the account number.
     */
    public String generateNumber(){
        int serialNumber = RANDOM.nextInt(SEED + 1);
        return String.format("%04d", serialNumber);
    }

    /**
     * Gets the branch associated with this account number.
     * @return The branch of the account.
     */
    public Branch getBranch() {
        return branch;
    }

    /**
     * Gets the account type associated with this account number.
     * @return The account type.
     */
    public AccountType getType() {
        return type;
    }

    /**
     * Updates the account type associated with this account number.
     * @param type The new account type.
     */
    public void setType(AccountType type){
        this.type = type;
    }

    /**
     * Gets the 4-digit serial number part of the account number.
     * @return A string representing the 4-digit serial number.
     */
    public String get4Number(){
        return number;
    }

    /**
     * Compares this account number to another based on their string
     * @param other The other account number to compare.
     * @return A negative, zero, or positive value
     */
    @Override
    public int compareTo (AccountNumber other){
        return this.toString().compareTo(other.toString());
    }

    /**
     * Converts the account number into a full string representation.
     * @return A formatted string representing the account number.
     */
    @Override
    public String toString() {
        return branch.getBranchCode() + type.getCode() + number;
    }

    /**
     * Checks whether this account number is equal to another object.
     * Two account numbers are equal if they have the same branch, type, and serial number.
     *
     * @param obj The object to compare against.
     * @return true if the objects are equal, false otherwise.
     */
    @Override
    public boolean equals (Object obj){
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;

        AccountNumber other = (AccountNumber) obj;

        return branch.equals(other.branch) && type.equals(other.type) && number.equals(other.number);
    }

}//end class
