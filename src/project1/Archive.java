package project1;

/**
 * The Archive class represents a collection of accounts stored in a linked list.
 * It provides methods to add accounts to the archive and print the list of accounts.
 * @author Christian Espinal, Joelany Morales
 */
public class Archive {

    private AccountNode first; //the head node of the linked list.

    /**
     * Represents a node in the linked list that stores an Account.
     */
    private static class AccountNode {
        private Account account;
        private AccountNode next;

        /**
         * Constructs an AccountNode with the given account.
         * @param account the account to be stored in this node.
         */
        public AccountNode(Account account) {
            this.account = account;
            this.next = null;
        }

        /**
         *Returns the account stored in this node.
         *@return the account stored in this node.
         */
        public Account getAccount() {
            return this.account;
        }
    }//end class

    /**
     *@param account the account to be added to the archive.
     */
    public void add(Account account) { //add to front of linked list.

        AccountNode newAccount = new AccountNode(account);
        newAccount.next = first;
        first = newAccount;

    }

    /**
     *Prints all accounts in the archive.
     */
    public void print() {
        AccountNode current = first;
        while (current != null) {
            System.out.println(current.getAccount());
            current = current.next;
        }
    }

}//end class
