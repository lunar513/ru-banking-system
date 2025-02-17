package project1;

/**
 * Serves as the entry point for executing the project.
 * Initializes and starts the project1.TransactionManager, which handles different transactions commands.
 * @author Christian Espinal, Joelany Morales.
 */
public class RunProject1 {
    public static void main(String[] args) {
        new TransactionManager().run();
    }
}
