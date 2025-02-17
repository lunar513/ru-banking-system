package project1;
import java.util.Random;

/**
 *
 * @author Christian Espinal, Joelany Morales
 */
public class AccountNumber implements Comparable <AccountNumber>{
    public static final int SEED = 9999;
    public static final int SEEDLENGTH = 4;
    private static final Random RANDOM = new Random();

    private Branch branch;
    private AccountType type;
    private String number;

    public AccountNumber(Branch branch, AccountType type) {
        this.branch = branch;
        this.type = type;
        this.number = generateNumber();
    }

    public String generateNumber(){
        int serialNumber = RANDOM.nextInt(SEED + 1);
        return String.format("%04d", serialNumber);
    }

    public Branch getBranch() {
        return branch;
    }

    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type){
        this.type = type;
    }

    public String get4Number(){
        return number;
    }

    @Override
    public int compareTo (AccountNumber other){
        return this.toString().compareTo(other.toString());
    }

    @Override
    public String toString() {
        return branch.getBranchCode() + type.getCode() + number;
    }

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
