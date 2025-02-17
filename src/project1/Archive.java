package project1;

/**
 *
 * @author Christian Espinal, Joelany Morales
 */
public class Archive {

    private AccountNode first; //the head node of the linked list

    /**
     *
     */
    private static class AccountNode {
        private Account account;
        private AccountNode next;

        /**
         *
         */
        public AccountNode(Account account) {
            this.account = account;
            this.next = null;
        }

        /**
         *
         */
        public Account getAccount() {
            return this.account;
        }
    }

    /**
     *
     */
    public void add(Account account) { //add to front of linked list

        AccountNode newAccount = new AccountNode(account);
        newAccount.next = first;
        first = newAccount;

    }

    /**
     *
     */
    public void print() { //print the linked list
        AccountNode current = first;
        while (current != null) {
            System.out.println(current.getAccount());
            current = current.next;
        }
    }

}
