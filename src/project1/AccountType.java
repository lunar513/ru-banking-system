package project1;

/**
 * Defines an project1.AccountType enum that represents the type of bank account.
 * Can be a checkings, savings, or moneymarket. Each with a unique code identifier. 
 * @author Christian Espinal, Joelany Morales
 */
public enum AccountType {

    CHECKING("01"),
    SAVINGS("02"),
    MONEYMARKET("03");

    private String code;

    /**
    * Constructs an AccountyType enum with the specified code.
    * @param code The unique code representing the account type.
    */
    AccountType (String code){

        this.code=code;
    }
    
    /**
     * Gets the account type's code. 
     * @return The account type code as a String.
     */
    public String getCode(){

        return code;
    }

    /**
     * Sets the account type's code. 
     * @param code The new code for the account type.  
     */
    public void setCode(String code){

        this.code = code;
    }
}

